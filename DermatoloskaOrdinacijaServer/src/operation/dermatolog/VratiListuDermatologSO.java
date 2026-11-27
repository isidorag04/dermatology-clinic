package operation.dermatolog;

import java.util.List;
import model.Dermatolog;
import model.Odo;
import operation.AbstractSO;

public class VratiListuDermatologSO extends AbstractSO {

    private List<Odo> list;

    public VratiListuDermatologSO() throws Exception {
        super();
    }

    @Override
    protected void preconditions(Object object) throws Exception {

        if (!(object instanceof Dermatolog)) {
            throw new Exception(
                    "Objekat mora biti dermatolog."
            );
        }
    }

    @Override
    protected void executeOperation(Object object) throws Exception {
        list = dbBroker.getAll((Dermatolog) object);
    }

    public List<Odo> getList() {
        return list;
    }
}
