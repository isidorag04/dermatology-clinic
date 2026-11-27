package operation.pacijent;

import model.Pacijent;
import operation.AbstractSO;

public class PromeniPacijentSO extends AbstractSO {

    public PromeniPacijentSO() throws Exception {
        super();
    }

    @Override
    protected void preconditions(Object object) throws Exception {

        // Provjera da je objekat Pacijent
        if (!(object instanceof Pacijent)) {
            throw new Exception("Objekat mora biti pacijent.");
        }

        Pacijent pacijent = (Pacijent) object;

        // ID mora biti > 0
        if (pacijent.getIdPacijent() <= 0) {
            throw new Exception("ID pacijenta mora biti veći od 0.");
        }

        // Ime - NOT NULL
        if (pacijent.getIme() == null
                || pacijent.getIme().trim().isEmpty()) {
            throw new Exception("Ime pacijenta je obavezno.");
        }

        // Prezime - NOT NULL
        if (pacijent.getPrezime() == null
                || pacijent.getPrezime().trim().isEmpty()) {
            throw new Exception("Prezime pacijenta je obavezno.");
        }

        // JMBG - NOT NULL i dužina 13
        if (pacijent.getJmbg() == null
                || pacijent.getJmbg().length() != 13) {
            throw new Exception(
                    "JMBG je obavezan i mora imati tačno 13 znakova."
            );
        }

        // Datum rođenja - NOT NULL
        if (pacijent.getDatumRodjenja() == null) {
            throw new Exception(
                    "Datum rođenja je obavezan."
            );
        }

        // Datum rođenja mora biti prije današnjeg datuma
        java.sql.Date danas
                = new java.sql.Date(System.currentTimeMillis());

        if (!pacijent.getDatumRodjenja().before(danas)) {
            throw new Exception(
                    "Datum rođenja mora biti prije današnjeg datuma."
            );
        }
        if (pacijent.getTipPacijenta() != null
                && pacijent.getTipPacijenta().getNaziv()
                        .equalsIgnoreCase("Neosigurani")
                && pacijent.getSubvencija() != 0) {

            throw new Exception(
                    "Neosigurani pacijent mora imati subvenciju 0."
            );
        }

        /*
         * Subvencija je double i zato u Javi
         * ne može imati null vrijednost.
         * NOT NULL ćemo obezbijediti u bazi.
         */
    }

    @Override
    protected void executeOperation(Object object) throws Exception {

        Pacijent pacijent = (Pacijent) object;

        if (!dbBroker.edit(pacijent)) {
            throw new Exception("Pacijent nije izmijenjen.");
        }
    }
}
