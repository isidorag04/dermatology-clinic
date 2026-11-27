package operation.pacijent;

import java.util.List;
import model.Pacijent;
import model.Odo;
import operation.AbstractSO;

public class VratiListuPacijentSO extends AbstractSO {

    private List<Odo> list;

    public VratiListuPacijentSO() throws Exception {
        super();
    }

    @Override
    protected void preconditions(Object object) throws Exception {

        if (!(object instanceof Pacijent)) {
            throw new Exception(
                    "Objekat mora biti pacijent."
            );
        }
    }

    @Override
    protected void executeOperation(Object object) throws Exception {
        list = dbBroker.getAllJoin((Pacijent) object);
    }

    public List<Odo> getList() {
        return list;
    }
}
