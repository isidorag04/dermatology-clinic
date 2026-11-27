package operation.tipPacijenta;

import model.TipPacijenta;
import operation.AbstractSO;

public class KreirajTipPacijentaSO extends AbstractSO {

    private int id;

    public KreirajTipPacijentaSO() throws Exception {
        super();
    }

    protected void preconditions(Object o) throws Exception {
        if (!(o instanceof TipPacijenta)) {
            throw new Exception("Neispravan objekat.");
        }
    }

    protected void executeOperation(Object o) throws Exception {
        id = dbBroker.add((TipPacijenta) o);
        if (id <= 0) {
            throw new Exception("Objekat nije sačuvan.");
        }
        ((TipPacijenta) o).setIdTipPacijenta(id);
    }

    public int getId() {
        return id;
    }
}
