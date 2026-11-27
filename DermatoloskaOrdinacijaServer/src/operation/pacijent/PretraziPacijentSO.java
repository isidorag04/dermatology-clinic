package operation.pacijent;

import model.Pacijent;
import operation.AbstractSO;

public class PretraziPacijentSO extends AbstractSO {

    private Pacijent result;

    public PretraziPacijentSO() throws Exception {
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
        Pacijent x = (Pacijent) object;
        x.setCondition("pacijent.idPacijent=" + x.getIdPacijent());
        result = (Pacijent) dbBroker.getObject(x);
        if (result == null) {
            throw new Exception("Pacijent nije pronađen.");
        }
    }

    public Pacijent getResult() {
        return result;
    }
}
