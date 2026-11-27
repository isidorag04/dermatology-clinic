package operation.stavkaRacuna;

import java.util.List;
import model.Odo;
import model.StavkaRacuna;
import operation.AbstractSO;

public class VratiListuStavkiRacunaSO extends AbstractSO {

    private List<Odo> list;

    public VratiListuStavkiRacunaSO() throws Exception {
        super();
    }

    @Override
    protected void preconditions(Object o) throws Exception {

        if (!(o instanceof StavkaRacuna)) {
            throw new Exception("Neispravna stavka računa.");
        }
    }

    protected void executeOperation(Object o) throws Exception {
        list = dbBroker.getAllJoin((StavkaRacuna) o);
    }

    public List<Odo> getList() {
        return list;
    }
}
