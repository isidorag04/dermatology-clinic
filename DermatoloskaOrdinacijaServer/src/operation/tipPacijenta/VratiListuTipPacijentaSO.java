package operation.tipPacijenta;

import java.util.List;
import model.TipPacijenta;
import model.Odo;
import operation.AbstractSO;

public class VratiListuTipPacijentaSO extends AbstractSO {

    private List<Odo> list;

    public VratiListuTipPacijentaSO() throws Exception {
        super();
    }

    protected void preconditions(Object o) throws Exception {
        if (!(o instanceof TipPacijenta)) {
            throw new Exception("Neispravan objekat.");
        }
    }

    protected void executeOperation(Object o) throws Exception {
        list = dbBroker.getAll((TipPacijenta) o);
    }

    public List<Odo> getList() {
        return list;
    }
}
