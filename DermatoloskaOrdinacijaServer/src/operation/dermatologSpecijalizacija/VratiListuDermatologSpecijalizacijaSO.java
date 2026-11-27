package operation.dermatologSpecijalizacija;

import java.util.List;
import model.Odo;
import model.DermatologSpecijalizacija;
import operation.AbstractSO;

public class VratiListuDermatologSpecijalizacijaSO extends AbstractSO {

    private List<Odo> list;

    public VratiListuDermatologSpecijalizacijaSO() throws Exception {
        super();
    }

    protected void preconditions(Object o) throws Exception {
        if (!(o instanceof DermatologSpecijalizacija)) {
            throw new Exception("Neispravan objekat.");
        }
    }

    protected void executeOperation(Object o) throws Exception {
        list = dbBroker.getAllJoin((DermatologSpecijalizacija) o);
    }

    public List<Odo> getList() {
        return list;
    }
}
