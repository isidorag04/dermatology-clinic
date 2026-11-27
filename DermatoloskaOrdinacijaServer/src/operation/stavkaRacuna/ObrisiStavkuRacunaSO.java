package operation.stavkaRacuna;

import model.StavkaRacuna;
import operation.AbstractSO;

public class ObrisiStavkuRacunaSO extends AbstractSO {

    public ObrisiStavkuRacunaSO() throws Exception {
        super();
    }

    @Override
    protected void preconditions(Object o) throws Exception {

        if (!(o instanceof StavkaRacuna)) {
            throw new Exception("Neispravna stavka računa.");
        }

        StavkaRacuna stavka = (StavkaRacuna) o;

        if (stavka.getRedniBroj() <= 0) {
            throw new Exception("Redni broj mora biti veći od 0.");
        }

        if (stavka.pretraziRacun() == null
                || stavka.pretraziRacun().getIdRacun() <= 0) {
            throw new Exception("Račun nije ispravan.");
        }
    }

    @Override
    protected void executeOperation(Object o) throws Exception {

        if (!dbBroker.delete((StavkaRacuna) o)) {
            throw new Exception("Stavka nije obrisana.");
        }
    }
}