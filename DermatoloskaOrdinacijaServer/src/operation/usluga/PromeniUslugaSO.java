package operation.usluga;

import model.Usluga;
import operation.AbstractSO;

public class PromeniUslugaSO extends AbstractSO {

    public PromeniUslugaSO() throws Exception {
        super();
    }

    @Override
    protected void preconditions(Object object) throws Exception {

        if (!(object instanceof Usluga)) {
            throw new Exception("Objekat mora biti usluga.");
        }

        Usluga usluga = (Usluga) object;

        if (usluga.getIdUsluga() <= 0) {
            throw new Exception(
                    "ID usluge mora biti veći od 0."
            );
        }

        if (usluga.getNaziv() == null
                || usluga.getNaziv().isBlank()) {
            throw new Exception(
                    "Naziv usluge ne smije biti prazan."
            );
        }

        if (usluga.getOpis() == null
                || usluga.getOpis().isBlank()) {
            throw new Exception(
                    "Opis usluge ne smije biti prazan."
            );
        }

        if (usluga.getCijena() <= 0) {
            throw new Exception(
                    "Cijena usluge mora biti veća od 0."
            );
        }
    }

    @Override
    protected void executeOperation(Object object) throws Exception {

        if (!dbBroker.edit((Usluga) object)) {
            throw new Exception(
                    "Usluga nije izmijenjena."
            );
        }
    }
}