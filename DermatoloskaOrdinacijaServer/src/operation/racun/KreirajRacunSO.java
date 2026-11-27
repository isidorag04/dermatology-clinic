package operation.racun;

import model.Racun;
import operation.AbstractSO;

public class KreirajRacunSO extends AbstractSO {

    private int id;

    public KreirajRacunSO() throws Exception {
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
        Racun x = (Racun) object;
        id = dbBroker.add(x);
        if (id <= 0) {
            throw new Exception("Racun nije sačuvan.");
        }
        x.setIdRacun(id);
    }

    public int getId() {
        return id;
    }
}
