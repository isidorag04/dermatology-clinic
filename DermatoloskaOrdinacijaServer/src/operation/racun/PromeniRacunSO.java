package operation.racun;

import java.util.ArrayList;
import java.util.List;
import model.Odo;
import model.Racun;
import model.StavkaRacuna;
import operation.AbstractSO;

public class PromeniRacunSO extends AbstractSO {

    public PromeniRacunSO() throws Exception {
        super();
    }

    @Override
    protected void preconditions(Object object) throws Exception {

        if (!(object instanceof Racun racun)) {
            throw new Exception("Objekat mora biti račun.");
        }

        if (racun.getIdRacun() <= 0) {
            throw new Exception("Neispravan ID računa.");
        }

        if (racun.getDatum() == null) {
            throw new Exception("Datum računa nije unesen.");
        }

        if (racun.pretraziPacijenta() == null
                || racun.pretraziPacijenta().getIdPacijent() <= 0) {
            throw new Exception("Pacijent nije izabran.");
        }

        if (racun.pretraziDermatologa() == null
                || racun.pretraziDermatologa().getIdDermatolog() <= 0) {
            throw new Exception("Dermatolog nije izabran.");
        }

        if (racun.getStavkeRacuna() == null
                || racun.getStavkeRacuna().isEmpty()) {
            throw new Exception("Račun mora imati najmanje jednu stavku.");
        }

        if (racun.getUkupanIznos() <= 0) {
            throw new Exception("Ukupan iznos mora biti veći od nule.");
        }
    }

    @Override
    protected void executeOperation(Object object) throws Exception {

        Racun racun = (Racun) object;

        // NOVO stanje - stiglo sa forme
        List<StavkaRacuna> noveStavke = racun.getStavkeRacuna();

        // STARE stavke - učitavamo iz baze
        StavkaRacuna kriterijum = new StavkaRacuna();
        kriterijum.setCondition(racun);

        List<Odo> listaOdo = dbBroker.getAllJoin(kriterijum);

        List<StavkaRacuna> stareStavke = new ArrayList<>();

        for (Odo odo : listaOdo) {
            stareStavke.add((StavkaRacuna) odo);
        }

        // 1. DELETE
        for (StavkaRacuna stara : stareStavke) {

            StavkaRacuna nova = pronadjiStavku(
                    noveStavke,
                    stara.getRedniBroj()
            );

            if (nova == null) {
                dbBroker.delete(stara);
            }
        }

        // 2. ADD ili EDIT
        for (StavkaRacuna nova : noveStavke) {

            nova.setRacun(racun);

            StavkaRacuna stara = pronadjiStavku(
                    stareStavke,
                    nova.getRedniBroj()
            );

            if (stara == null) {

                // nema je među starim -> ADD
                dbBroker.add(nova);

            } else if (stavkaPromijenjena(stara, nova)) {

                // postoji, ali je promijenjena -> EDIT
                dbBroker.edit(nova);
            }
        }

        // Izmjena samog računa
        if (!dbBroker.edit(racun)) {
            throw new Exception("Račun nije izmijenjen.");
        }
    }

    private StavkaRacuna pronadjiStavku(
            List<StavkaRacuna> lista,
            int redniBroj) {

        for (StavkaRacuna stavka : lista) {

            if (stavka.getRedniBroj() == redniBroj) {
                return stavka;
            }
        }

        return null;
    }

    private boolean stavkaPromijenjena(
            StavkaRacuna stara,
            StavkaRacuna nova) {

        return stara.getKolicina() != nova.getKolicina()
                || Double.compare(
                        stara.getCijena(),
                        nova.getCijena()
                ) != 0
                || Double.compare(
                        stara.getIznos(),
                        nova.getIznos()
                ) != 0
                || stara.pretraziUslugu().getIdUsluga()
                != nova.pretraziUslugu().getIdUsluga();
    }
}
