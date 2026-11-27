package operation.stavkaRacuna;

import model.StavkaRacuna;
import operation.AbstractSO;

public class PromeniStavkuRacunaSO extends AbstractSO {

    public PromeniStavkuRacunaSO() throws Exception {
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

        if (stavka.pretraziUslugu() == null
                || stavka.pretraziUslugu().getIdUsluga() <= 0) {
            throw new Exception("Usluga nije ispravna.");
        }

        if (stavka.getKolicina() <= 0) {
            throw new Exception("Količina mora biti veća od 0.");
        }

        if (stavka.getCijena() <= 0) {
            throw new Exception("Cijena mora biti veća od 0.");
        }

        stavka.izracunajIznos();

        if (stavka.getIznos() <= 0) {
            throw new Exception("Iznos mora biti veći od 0.");
        }
    }

    @Override
    protected void executeOperation(Object o) throws Exception {

        StavkaRacuna stavka = (StavkaRacuna) o;

        stavka.izracunajIznos();

        if (!dbBroker.edit(stavka)) {
            throw new Exception("Stavka nije izmijenjena.");
        }
    }
}
