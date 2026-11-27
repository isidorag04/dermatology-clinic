package operation.racun;

import model.Racun;
import operation.AbstractSO;

public class PretraziRacunSO extends AbstractSO {

    private Racun result;

    public PretraziRacunSO() throws Exception {
        super();
    }

    @Override
    protected void preconditions(Object object) throws Exception {
        if (!(object instanceof Racun x) || x.getIdRacun() <= 0) {
            throw new Exception("Neispravan racun.");
        }
    }

    @Override
    protected void executeOperation(Object object) throws Exception {
        Racun x = (Racun) object;
        x.setCondition("racun.idRacun=" + x.getIdRacun());
        result = (Racun) dbBroker.getObject(x);
        if (result == null) {
            throw new Exception("Racun nije pronađen.");
        }
    }

    public Racun getResult() {
        return result;
    }
}
