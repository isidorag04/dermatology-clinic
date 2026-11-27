package operation.racun;

import java.util.List;
import model.Odo;
import model.Racun;
import model.StavkaRacuna;
import operation.AbstractSO;

public class ObrisiRacunSO extends AbstractSO {

    public ObrisiRacunSO() throws Exception {
        super();
    }

    @Override
    protected void preconditions(Object object) throws Exception {

        if (!(object instanceof Racun racun)
                || racun.getIdRacun() <= 0) {

            throw new Exception("Neispravan račun.");
        }
    }

    @Override
    protected void executeOperation(Object object) throws Exception {

        Racun racun = (Racun) object;

        // Pronađi sve stavke ovog računa
        StavkaRacuna kriterijum = new StavkaRacuna();
        kriterijum.setCondition(racun);

        List<Odo> stavke = dbBroker.getAllJoin(kriterijum);

        // Prvo obriši stavke
        for (Odo odo : stavke) {

            StavkaRacuna stavka = (StavkaRacuna) odo;

            if (!dbBroker.delete(stavka)) {
                throw new Exception(
                        "Stavka računa nije obrisana."
                );
            }
        }

        // Tek onda račun
        if (!dbBroker.delete(racun)) {
            throw new Exception(
                    "Račun nije obrisan."
            );
        }
    }
}
