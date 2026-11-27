package operation.pacijent;

import java.util.Date;
import model.Pacijent;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;

public class KreirajPacijentSOTest {

    private KreirajPacijentSO so;
    private Pacijent pacijent;

    @Before
    public void setUp() throws Exception {
        so = new KreirajPacijentSO();
        pacijent = new Pacijent();
    }

    @After
    public void tearDown() {
        so = null;
        pacijent = null;
    }

    @Test
public void testPredusloviIspravan() throws Exception {
    pacijent.setIme("Ana");
    pacijent.setPrezime("Petrović");
    pacijent.setJmbg("1234567890123");
    pacijent.setDatumRodjenja(java.sql.Date.valueOf("2000-01-01"));

    so.preconditions(pacijent);
}

    @Test(expected = Exception.class)
    public void testPredusloviNeispravanObjekat() throws Exception {
        so.preconditions(new Object());
    }

    @Test(expected = Exception.class)
    public void testPredusloviNull() throws Exception {
        so.preconditions(null);
    }
}
