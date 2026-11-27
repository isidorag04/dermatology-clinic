package operation.specijalizacija;

import java.util.List;
import model.Specijalizacija;
import model.Odo;
import operation.AbstractSO;

public class VratiListuSpecijalizacijaSO extends AbstractSO {

    private List<Odo> list;

    public VratiListuSpecijalizacijaSO() throws Exception {
        super();
    }

    protected void preconditions(Object o) throws Exception {
        if (!(o instanceof Specijalizacija)) {
            throw new Exception("Neispravan objekat.");
        }
    }

    protected void executeOperation(Object o) throws Exception {
        list = dbBroker.getAll((Specijalizacija) o);
    }

    public List<Odo> getList() {
        return list;
    }
}
