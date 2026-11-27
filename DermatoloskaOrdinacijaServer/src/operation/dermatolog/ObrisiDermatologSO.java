package operation.dermatolog;

import model.Dermatolog;
import operation.AbstractSO;

public class ObrisiDermatologSO extends AbstractSO {

    public ObrisiDermatologSO() throws Exception {
        super();
    }

    @Override
    protected void preconditions(Object object) throws Exception {

        if (!(object instanceof Dermatolog)) {
            throw new Exception("Objekat mora biti dermatolog.");
        }

        Dermatolog dermatolog = (Dermatolog) object;

        if (dermatolog.getIdDermatolog() <= 0) {
            throw new Exception(
                    "ID dermatologa mora biti veći od 0."
            );
        }
    }

    @Override
    protected void executeOperation(Object object) throws Exception {
        if (!dbBroker.delete((Dermatolog) object)) {
            throw new Exception("Dermatolog nije obrisan.");
        }
    }
}
