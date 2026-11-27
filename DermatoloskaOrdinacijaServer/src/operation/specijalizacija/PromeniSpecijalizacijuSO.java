package operation.specijalizacija;

import model.Specijalizacija;
import operation.AbstractSO;

public class PromeniSpecijalizacijuSO extends AbstractSO {

    public PromeniSpecijalizacijuSO() throws Exception {
        super();
    }

    @Override
    protected void preconditions(Object object) throws Exception {
        if (!(object instanceof Specijalizacija spec) || spec.getIdSpecijalizacija() <= 0) {
            throw new Exception("Neispravna specijalizacija.");
        }
    }

    @Override
    protected void executeOperation(Object object) throws Exception {
        if (!dbBroker.edit((Specijalizacija) object)) {
            throw new Exception("Specijalizacija nije promenjena.");
        }
    }
}
