package operation.racun;

import java.util.List;
import model.Racun;
import model.Odo;
import operation.AbstractSO;

public class VratiListuRacunSO extends AbstractSO {

    private List<Odo> list;

    public VratiListuRacunSO() throws Exception {
        super();
    }

    @Override
    protected void preconditions(Object object) throws Exception {
        if (!(object instanceof Racun)) {
            throw new Exception("Objekat mora biti racun.");
        }
    }

    @Override
    protected void executeOperation(Object object) throws Exception {
        list = dbBroker.getAllJoin((Racun) object);
    }

    public List<Odo> getList() {
        return list;
    }
}
