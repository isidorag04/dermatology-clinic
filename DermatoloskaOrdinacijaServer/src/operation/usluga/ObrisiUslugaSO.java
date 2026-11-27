package operation.usluga;

import model.Usluga;
import operation.AbstractSO;

public class ObrisiUslugaSO extends AbstractSO {

    public ObrisiUslugaSO() throws Exception {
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

        if (!dbBroker.delete((Usluga) object)) {
            throw new Exception("Usluga nije obrisana.");
        }
    }
}
