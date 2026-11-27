package operation.pacijent;

import model.Pacijent;
import operation.AbstractSO;

public class ObrisiPacijentSO extends AbstractSO {

    public ObrisiPacijentSO() throws Exception {
        super();
    }

    @Override
    protected void preconditions(Object object) throws Exception {

        if (!(object instanceof Pacijent)) {
            throw new Exception("Objekat mora biti pacijent.");
        }

        Pacijent pacijent = (Pacijent) object;

        if (pacijent.getIdPacijent() <= 0) {
            throw new Exception(
                    "ID pacijenta mora biti veći od 0."
            );
        }
    }

    @Override
    protected void executeOperation(Object object) throws Exception {
        if (!dbBroker.delete((Pacijent) object)) {
            throw new Exception("Pacijent nije obrisan.");
        }
    }
}
