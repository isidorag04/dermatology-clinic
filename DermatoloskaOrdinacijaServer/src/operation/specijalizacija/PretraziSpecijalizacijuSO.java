package operation.specijalizacija;

import model.Specijalizacija;
import operation.AbstractSO;

public class PretraziSpecijalizacijuSO extends AbstractSO {

    private Specijalizacija result;

    public PretraziSpecijalizacijuSO() throws Exception {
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
        result = (Specijalizacija) dbBroker.getObject((Specijalizacija) object);
        if (result == null) {
            throw new Exception("Specijalizacija nije pronađena.");
        }
    }

    public Specijalizacija getResult() {
        return result;
    }
}
