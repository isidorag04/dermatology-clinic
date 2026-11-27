package operation.dermatolog;

import model.Dermatolog;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;

public class PrijaviDermatologSOTest {

    private PrijaviDermatologSO so;
    private Dermatolog dermatolog;

    @Before
    public void setUp() throws Exception {
        so = new PrijaviDermatologSO();
        dermatolog = new Dermatolog();
    }

    @After
    public void tearDown() {
        so = null;
        dermatolog = null;
    }

    @Test
    public void testPredusloviIspravan() throws Exception {
        dermatolog.setKorisnickoIme("test");
        dermatolog.setLozinka("test1234");

        so.preconditions(dermatolog);
    }

    @Test(expected = Exception.class)
    public void testPredusloviNeispravanObjekat() throws Exception {
        so.preconditions(new Object());
    }

    @Test(expected = Exception.class)
    public void testPredusloviNull() throws Exception {
        so.preconditions(null);
    }

    @Test(expected = Exception.class)
    public void testPredusloviPraznoKorisnickoIme() throws Exception {
        dermatolog.setKorisnickoIme("");
        dermatolog.setLozinka("test1234");

        so.preconditions(dermatolog);
    }

    @Test(expected = Exception.class)
    public void testPredusloviPraznaLozinka() throws Exception {
        dermatolog.setKorisnickoIme("test");
        dermatolog.setLozinka("");

        so.preconditions(dermatolog);
    }
}