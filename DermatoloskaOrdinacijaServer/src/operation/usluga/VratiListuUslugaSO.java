package operation.usluga;

import java.util.List;
import model.Usluga;
import model.Odo;
import operation.AbstractSO;

public class VratiListuUslugaSO extends AbstractSO {

    private List<Odo> list;

    public VratiListuUslugaSO() throws Exception {
        super();
    }

    @Override
    protected void preconditions(Object object) throws Exception {
        if (!(object instanceof Usluga)) {
            throw new Exception("Objekat mora biti usluga.");
        }
    }

    @Override
    protected void executeOperation(Object object) throws Exception {
        list = dbBroker.getAll((Usluga) object);
    }

    public List<Odo> getList() {
        return list;
    }
}
