package operation.tipPacijenta;

import model.TipPacijenta;
import operation.AbstractSO;

public class PromeniTipPacijentaSO extends AbstractSO {

    public PromeniTipPacijentaSO() throws Exception {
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
        if (!dbBroker.edit((TipPacijenta) object)) {
            throw new Exception("Tip pacijenta nije promenjen.");
        }
    }
}
