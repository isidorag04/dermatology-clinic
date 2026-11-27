package operation.dermatologSpecijalizacija;

import model.DermatologSpecijalizacija;
import operation.AbstractSO;

public class KreirajDermatologSpecijalizacijaSO extends AbstractSO {

    public KreirajDermatologSpecijalizacijaSO() throws Exception {
        super();
    }

    protected void preconditions(Object o) throws Exception {
        if (!(o instanceof DermatologSpecijalizacija)) {
            throw new Exception("Neispravna specijalizacija dermatologa.");
        }
    }

    protected void executeOperation(Object o) throws Exception {
        dbBroker.add((DermatologSpecijalizacija) o);
    }
}
