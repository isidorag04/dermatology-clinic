package operation.usluga;

import model.Usluga;
import operation.AbstractSO;

public class PretraziUslugaSO extends AbstractSO {

    private Usluga result;

    public PretraziUslugaSO() throws Exception {
        super();
    }

    @Override
    protected void preconditions(Object object) throws Exception {

        if (!(object instanceof Usluga x)
                || x.getIdUsluga() <= 0) {
            throw new Exception("Neispravna usluga.");
        }
    }

    @Override
    protected void executeOperation(Object object) throws Exception {

        Usluga x = (Usluga) object;

        x.setCondition(
                "usluga.idUsluga=" + x.getIdUsluga()
        );

        result = (Usluga) dbBroker.getObject(x);

        if (result == null) {
            throw new Exception(
                    "Usluga nije pronađena."
            );
        }
    }

    public Usluga getResult() {
        return result;
    }
}
