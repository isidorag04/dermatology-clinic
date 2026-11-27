package operation.dermatolog;

import model.Dermatolog;
import operation.AbstractSO;

public class PretraziDermatologSO extends AbstractSO {

    private Dermatolog result;

    public PretraziDermatologSO() throws Exception {
        super();
    }

    @Override
    protected void preconditions(Object object) throws Exception {

        if (!(object instanceof Dermatolog)) {
            throw new Exception("Objekat mora biti dermatolog.");
        }

        Dermatolog dermatolog = (Dermatolog) object;

        if (dermatolog.getIdDermatolog() <= 0) {
            throw new Exception(
                    "ID dermatologa mora biti veći od 0."
            );
        }
    }

    @Override
    protected void executeOperation(Object object) throws Exception {
        Dermatolog x = (Dermatolog) object;
        x.setCondition("dermatolog.idDermatolog=" + x.getIdDermatolog());
        result = (Dermatolog) dbBroker.getObject(x);
        if (result == null) {
            throw new Exception("Dermatolog nije pronađen.");
        }
    }

    public Dermatolog getResult() {
        return result;
    }
}
