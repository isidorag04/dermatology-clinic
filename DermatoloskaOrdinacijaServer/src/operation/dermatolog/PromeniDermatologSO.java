package operation.dermatolog;

import model.Dermatolog;
import operation.AbstractSO;

public class PromeniDermatologSO extends AbstractSO {

    public PromeniDermatologSO() throws Exception {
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

        if (dermatolog.getIme() == null
                || dermatolog.getIme().trim().isEmpty()) {
            throw new Exception("Ime dermatologa je obavezno.");
        }

        if (dermatolog.getPrezime() == null
                || dermatolog.getPrezime().trim().isEmpty()) {
            throw new Exception("Prezime dermatologa je obavezno.");
        }

        if (dermatolog.getKorisnickoIme() == null
                || dermatolog.getKorisnickoIme().trim().isEmpty()) {
            throw new Exception("Korisničko ime je obavezno.");
        }

        if (dermatolog.getKontaktTelefon() == null
                || dermatolog.getKontaktTelefon().trim().isEmpty()) {
            throw new Exception("Kontakt telefon je obavezan.");
        }

        if (dermatolog.getEmail() == null
                || dermatolog.getEmail().trim().isEmpty()) {
            throw new Exception("Email je obavezan.");
        }

        if (dermatolog.getLozinka() == null
                || dermatolog.getLozinka().trim().isEmpty()) {
            throw new Exception("Lozinka je obavezna.");
        }

        if (dermatolog.getLozinka().length() < 8) {
            throw new Exception(
                    "Lozinka mora imati najmanje 8 karaktera."
            );
        }

        if (dermatolog.getLozinka()
                .equals(dermatolog.getKorisnickoIme())) {
            throw new Exception(
                    "Lozinka ne smije biti ista kao korisničko ime."
            );
        }
    }

    @Override
    protected void executeOperation(Object object) throws Exception {

        Dermatolog dermatolog = (Dermatolog) object;

        if (!dbBroker.edit(dermatolog)) {
            throw new Exception(
                    "Dermatolog nije izmijenjen."
            );
        }
    }
}
