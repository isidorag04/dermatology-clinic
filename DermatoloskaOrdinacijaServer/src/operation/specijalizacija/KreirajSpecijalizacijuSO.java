package operation.specijalizacija;

import model.Specijalizacija;
import operation.AbstractSO;

public class KreirajSpecijalizacijuSO extends AbstractSO {

    private int id;

    public KreirajSpecijalizacijuSO() throws Exception {
        super();
    }

    protected void preconditions(Object o) throws Exception {
        if (!(o instanceof Specijalizacija)) {
            throw new Exception("Neispravan objekat.");
        }
    }

    protected void executeOperation(Object o) throws Exception {
        id = dbBroker.add((Specijalizacija) o);
        if (id <= 0) {
            throw new Exception("Objekat nije sačuvan.");
        }
        ((Specijalizacija) o).setIdSpecijalizacija(id);
    }

    public int getId() {
        return id;
    }
}
