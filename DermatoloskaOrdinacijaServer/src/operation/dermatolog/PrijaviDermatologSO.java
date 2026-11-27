/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package operation.dermatolog;

import model.Dermatolog;
import operation.AbstractSO;

public class PrijaviDermatologSO extends AbstractSO {

    private Dermatolog dermatolog;

    public PrijaviDermatologSO() throws Exception {
        super();
    }

    @Override
    protected void preconditions(Object object) throws Exception {

        if (!(object instanceof Dermatolog)) {
            throw new Exception("Objekat mora biti dermatolog.");
        }

        Dermatolog d = (Dermatolog) object;

        if (d.getKorisnickoIme() == null
                || d.getKorisnickoIme().isBlank()) {
            throw new Exception(
                    "Korisničko ime nije uneseno."
            );
        }

        if (d.getLozinka() == null
                || d.getLozinka().isBlank()) {
            throw new Exception(
                    "Lozinka nije unesena."
            );
        }

        if (d.getLozinka().length() < 8) {
            throw new Exception(
                    "Lozinka mora imati najmanje 8 karaktera."
            );
        }

        if (d.getLozinka().equals(d.getKorisnickoIme())) {
            throw new Exception(
                    "Lozinka ne smije biti ista kao korisničko ime."
            );
        }
    }

    @Override
    protected void executeOperation(Object object) throws Exception {

        Dermatolog trazeniDermatolog = (Dermatolog) object;

        trazeniDermatolog.setCondition(
                "dermatolog.korisnickoIme='"
                + trazeniDermatolog.getKorisnickoIme()
                + "' AND dermatolog.lozinka='"
                + trazeniDermatolog.getLozinka()
                + "'"
        );

        dermatolog = (Dermatolog) dbBroker.getObject(trazeniDermatolog);

        if (dermatolog == null) {
            throw new Exception("Pogrešno korisničko ime ili lozinka.");
        }
    }

    public Dermatolog pretraziDermatologa() {
        return dermatolog;
    }
}
