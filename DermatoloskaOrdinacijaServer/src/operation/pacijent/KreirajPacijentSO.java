package operation.pacijent;

import model.Pacijent;
import operation.AbstractSO;

public class KreirajPacijentSO extends AbstractSO {

    private int id;

    public KreirajPacijentSO() throws Exception {
        super();
    }

    @Override
    protected void preconditions(Object object) throws Exception {

        if (!(object instanceof Pacijent)) {
            throw new Exception("Objekat mora biti pacijent.");
        }

        Pacijent pacijent = (Pacijent) object;

        if (pacijent.getIme() == null
                || pacijent.getIme().trim().isEmpty()) {
            throw new Exception("Ime pacijenta je obavezno.");
        }

        if (pacijent.getPrezime() == null
                || pacijent.getPrezime().trim().isEmpty()) {
            throw new Exception("Prezime pacijenta je obavezno.");
        }

        if (pacijent.getJmbg() == null
                || pacijent.getJmbg().length() != 13) {
            throw new Exception(
                    "JMBG je obavezan i mora imati tačno 13 znakova."
            );
        }

        if (pacijent.getDatumRodjenja() == null) {
            throw new Exception(
                    "Datum rođenja je obavezan."
            );
        }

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
         * Subvencija je tipa double,
         * pa u Javi ne može biti null.
         *
         * NOT NULL ograničenje za subvenciju
         * obezbjeđujemo u bazi.
         */
    }

    @Override
    protected void executeOperation(Object object) throws Exception {

        Pacijent x = (Pacijent) object;

        id = dbBroker.add(x);

        if (id <= 0) {
            throw new Exception("Pacijent nije sačuvan.");
        }

        x.setIdPacijent(id);
    }

    public int getId() {
        return id;
    }
}
