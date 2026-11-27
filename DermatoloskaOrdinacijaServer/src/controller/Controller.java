package controller;

import java.util.List;
import model.*;
import operation.dermatolog.*;
import operation.pacijent.*;
import operation.usluga.*;
import operation.racun.*;
import operation.specijalizacija.*;
import operation.tipPacijenta.*;
import operation.stavkaRacuna.*;
import operation.dermatologSpecijalizacija.*;

public class Controller {

    private static Controller instance;

    private Controller() {
    }

    public static Controller getInstance() {
        if (instance == null) {
            instance = new Controller();
        }
        return instance;
    }

    public Dermatolog prijaviDermatologa(Dermatolog x) throws Exception {
        PrijaviDermatologSO so = new PrijaviDermatologSO();
        so.execute(x);
        return so.pretraziDermatologa();
    }

    public int kreirajPacijenta(Pacijent x) throws Exception {
        KreirajPacijentSO so = new KreirajPacijentSO();
        so.execute(x);
        return so.getId();
    }

    public void promeniPacijenta(Pacijent x) throws Exception {
        new PromeniPacijentSO().execute(x);
    }

    public void obrisiPacijenta(Pacijent x) throws Exception {
        new ObrisiPacijentSO().execute(x);
    }

    public List<Odo> vratiListuPacijenata(Pacijent x) throws Exception {
        VratiListuPacijentSO so = new VratiListuPacijentSO();
        so.execute(x);
        return so.getList();
    }

    public Pacijent pretraziPacijenta(Pacijent x) throws Exception {
        PretraziPacijentSO so = new PretraziPacijentSO();
        so.execute(x);
        return so.getResult();
    }

    public int kreirajDermatologa(Dermatolog x) throws Exception {
        KreirajDermatologSO so = new KreirajDermatologSO();
        so.execute(x);
        return so.getId();
    }

    public void promeniDermatologa(Dermatolog x) throws Exception {
        new PromeniDermatologSO().execute(x);
    }

    public void obrisiDermatologa(Dermatolog x) throws Exception {
        new ObrisiDermatologSO().execute(x);
    }

    public List<Odo> vratiListuDermatologa(Dermatolog x) throws Exception {
        VratiListuDermatologSO so = new VratiListuDermatologSO();
        so.execute(x);
        return so.getList();
    }

    public Dermatolog pretraziDermatologa(Dermatolog x) throws Exception {
        PretraziDermatologSO so = new PretraziDermatologSO();
        so.execute(x);
        return so.getResult();
    }

    public int kreirajUslugu(Usluga x) throws Exception {
        KreirajUslugaSO so = new KreirajUslugaSO();
        so.execute(x);
        return so.getId();
    }

    public void promeniUslugu(Usluga x) throws Exception {
        new PromeniUslugaSO().execute(x);
    }

    public void obrisiUslugu(Usluga x) throws Exception {
        new ObrisiUslugaSO().execute(x);
    }

    public List<Odo> vratiListuUsluga(Usluga x) throws Exception {
        VratiListuUslugaSO so = new VratiListuUslugaSO();
        so.execute(x);
        return so.getList();
    }

    public Usluga pretraziUslugu(Usluga x) throws Exception {
        PretraziUslugaSO so = new PretraziUslugaSO();
        so.execute(x);
        return so.getResult();
    }

    public int kreirajRacun(Racun x) throws Exception {
        KreirajRacunSO so = new KreirajRacunSO();
        so.execute(x);
        return so.getId();
    }

    public void promeniRacun(Racun x) throws Exception {
        new PromeniRacunSO().execute(x);
    }

    public void obrisiRacun(Racun x) throws Exception {
        new ObrisiRacunSO().execute(x);
    }

    public List<Odo> vratiListuRacuna(Racun x) throws Exception {
        VratiListuRacunSO so = new VratiListuRacunSO();
        so.execute(x);
        return so.getList();
    }

    public Racun pretraziRacun(Racun x) throws Exception {
        PretraziRacunSO so = new PretraziRacunSO();
        so.execute(x);
        return so.getResult();
    }

    public int kreirajSpecijalizaciju(Specijalizacija x) throws Exception {
        KreirajSpecijalizacijuSO so = new KreirajSpecijalizacijuSO();
        so.execute(x);
        return so.getId();
    }

    public void promeniSpecijalizaciju(Specijalizacija x) throws Exception {
        new PromeniSpecijalizacijuSO().execute(x);
    }

    public void obrisiSpecijalizaciju(Specijalizacija x) throws Exception {
        new ObrisiSpecijalizacijuSO().execute(x);
    }

    public void ubaciSpecijalizacije(Dermatolog dermatolog) throws Exception {

        UbaciSpecijalizacijeSO so
                = new UbaciSpecijalizacijeSO();

        so.execute(dermatolog);
    }

    public Specijalizacija pretraziSpecijalizaciju(Specijalizacija x) throws Exception {
        PretraziSpecijalizacijuSO so = new PretraziSpecijalizacijuSO();
        so.execute(x);
        return so.getResult();
    }

    public List<Odo> vratiListuSpecijalizacija(Specijalizacija x) throws Exception {
        VratiListuSpecijalizacijaSO so = new VratiListuSpecijalizacijaSO();
        so.execute(x);
        return so.getList();
    }

    public int kreirajTipPacijenta(TipPacijenta x) throws Exception {
        KreirajTipPacijentaSO so = new KreirajTipPacijentaSO();
        so.execute(x);
        return so.getId();
    }

    public void promeniTipPacijenta(TipPacijenta x) throws Exception {
        new PromeniTipPacijentaSO().execute(x);
    }

    public void obrisiTipPacijenta(TipPacijenta x) throws Exception {
        new ObrisiTipPacijentaSO().execute(x);
    }

    public TipPacijenta pretraziTipPacijenta(TipPacijenta x) throws Exception {
        PretraziTipPacijentaSO so = new PretraziTipPacijentaSO();
        so.execute(x);
        return so.getResult();
    }

    public List<Odo> vratiListuTipovaPacijenata(TipPacijenta x) throws Exception {
        VratiListuTipPacijentaSO so = new VratiListuTipPacijentaSO();
        so.execute(x);
        return so.getList();
    }

    public void kreirajStavkuRacuna(StavkaRacuna x) throws Exception {
        new KreirajStavkuRacunaSO().execute(x);
    }

    public void promeniStavkuRacuna(StavkaRacuna x) throws Exception {
        new PromeniStavkuRacunaSO().execute(x);
    }

    public void obrisiStavkuRacuna(StavkaRacuna x) throws Exception {
        new ObrisiStavkuRacunaSO().execute(x);
    }

    public List<Odo> vratiListuStavkiRacuna(StavkaRacuna x) throws Exception {
        VratiListuStavkiRacunaSO so = new VratiListuStavkiRacunaSO();
        so.execute(x);
        return so.getList();
    }

    public void kreirajDermatologSpecijalizaciju(DermatologSpecijalizacija x) throws Exception {
        new KreirajDermatologSpecijalizacijaSO().execute(x);
    }

    public List<Odo> vratiListuDermatologSpecijalizacija(DermatologSpecijalizacija x) throws Exception {
        VratiListuDermatologSpecijalizacijaSO so = new VratiListuDermatologSpecijalizacijaSO();
        so.execute(x);
        return so.getList();
    }
}
