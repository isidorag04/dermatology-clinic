package operation.tipPacijenta;

import model.TipPacijenta;
import operation.AbstractSO;

public class PretraziTipPacijentaSO extends AbstractSO {

    private TipPacijenta result;

    public PretraziTipPacijentaSO() throws Exception {
        super();
    }

    @Override
    protected void preconditions(Object object) throws Exception {
        if (!(object instanceof TipPacijenta tip) || tip.getIdTipPacijenta() <= 0) {
            throw new Exception("Neispravan tip pacijenta.");
        }
    }

    @Override
    protected void executeOperation(Object object) throws Exception {
        result = (TipPacijenta) dbBroker.getObject((TipPacijenta) object);
        if (result == null) {
            throw new Exception("Tip pacijenta nije pronađen.");
        }
    }

    public TipPacijenta getResult() {
        return result;
    }
}
