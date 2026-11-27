package controller;

import communication.Operation;
import communication.Receiver;
import communication.Request;
import communication.Response;
import communication.Sender;
import java.io.IOException;
import java.net.Socket;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import model.*;

public class ClientController {

    private Socket socket;
    private Sender sender;
    private Receiver receiver;

    public ClientController() {
        try {
            socket = new Socket("localhost", 9000);
            sender = new Sender(socket);
            receiver = new Receiver(socket);
        } catch (IOException ex) {
            Logger.getLogger(ClientController.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    public Dermatolog prijaviDermatologa(Dermatolog dermatolog) throws Exception {
        return (Dermatolog) sendRequest(Operation.PRIJAVI_DERMATOLOG, dermatolog);
    }

    public int kreirajPacijenta(Pacijent pacijent) throws Exception {
        return (Integer) sendRequest(Operation.KREIRAJ_PACIJENT, pacijent);
    }

    public void promeniPacijenta(Pacijent pacijent) throws Exception {
        sendRequest(Operation.PROMENI_PACIJENT, pacijent);
    }

    public void obrisiPacijenta(Pacijent pacijent) throws Exception {
        sendRequest(Operation.OBRISI_PACIJENT, pacijent);
    }

    public Pacijent pretraziPacijenta(Pacijent pacijent) throws Exception {
        return (Pacijent) sendRequest(Operation.PRETRAZI_PACIJENT, pacijent);
    }

    @SuppressWarnings("unchecked")
    public List<Odo> vratiListuPacijenata(Pacijent kriterijum) throws Exception {
        return (List<Odo>) sendRequest(Operation.VRATI_LISTU_PACIJENT, kriterijum);
    }

    public int kreirajDermatologa(Dermatolog dermatolog) throws Exception {
        return (Integer) sendRequest(Operation.KREIRAJ_DERMATOLOG, dermatolog);
    }

    public void promeniDermatologa(Dermatolog dermatolog) throws Exception {
        sendRequest(Operation.PROMENI_DERMATOLOG, dermatolog);
    }

    public void obrisiDermatologa(Dermatolog dermatolog) throws Exception {
        sendRequest(Operation.OBRISI_DERMATOLOG, dermatolog);
    }

    public Dermatolog pretraziDermatologa(Dermatolog dermatolog) throws Exception {
        return (Dermatolog) sendRequest(Operation.PRETRAZI_DERMATOLOG, dermatolog);
    }

    @SuppressWarnings("unchecked")
    public List<Odo> vratiListuDermatologa(Dermatolog kriterijum) throws Exception {
        return (List<Odo>) sendRequest(Operation.VRATI_LISTU_DERMATOLOG, kriterijum);
    }

    public int kreirajUslugu(Usluga usluga) throws Exception {
        return (Integer) sendRequest(Operation.KREIRAJ_USLUGU, usluga);
    }

    public void promeniUslugu(Usluga usluga) throws Exception {
        sendRequest(Operation.PROMENI_USLUGU, usluga);
    }

    public void obrisiUslugu(Usluga usluga) throws Exception {
        sendRequest(Operation.OBRISI_USLUGU, usluga);
    }

    public Usluga pretraziUslugu(Usluga usluga) throws Exception {
        return (Usluga) sendRequest(Operation.PRETRAZI_USLUGU, usluga);
    }

    @SuppressWarnings("unchecked")
    public List<Odo> vratiListuUsluga(Usluga kriterijum) throws Exception {
        return (List<Odo>) sendRequest(Operation.VRATI_LISTU_USLUGA, kriterijum);
    }

    public int kreirajSpecijalizaciju(Specijalizacija specijalizacija) throws Exception {
        return (Integer) sendRequest(Operation.KREIRAJ_SPECIJALIZACIJU, specijalizacija);
    }

    public void promeniSpecijalizaciju(Specijalizacija specijalizacija) throws Exception {
        sendRequest(Operation.PROMENI_SPECIJALIZACIJU, specijalizacija);
    }

    public void obrisiSpecijalizaciju(Specijalizacija specijalizacija) throws Exception {
        sendRequest(Operation.OBRISI_SPECIJALIZACIJU, specijalizacija);
    }

    public Specijalizacija pretraziSpecijalizaciju(Specijalizacija specijalizacija) throws Exception {
        return (Specijalizacija) sendRequest(Operation.PRETRAZI_SPECIJALIZACIJU, specijalizacija);
    }

    @SuppressWarnings("unchecked")
    public List<Odo> vratiListuSpecijalizacija(Specijalizacija kriterijum) throws Exception {
        return (List<Odo>) sendRequest(Operation.VRATI_LISTU_SPECIJALIZACIJA, kriterijum);
    }

    public int kreirajTipPacijenta(TipPacijenta tipPacijenta) throws Exception {
        return (Integer) sendRequest(Operation.KREIRAJ_TIP_PACIJENTA, tipPacijenta);
    }

    public void promeniTipPacijenta(TipPacijenta tipPacijenta) throws Exception {
        sendRequest(Operation.PROMENI_TIP_PACIJENTA, tipPacijenta);
    }

    public void obrisiTipPacijenta(TipPacijenta tipPacijenta) throws Exception {
        sendRequest(Operation.OBRISI_TIP_PACIJENTA, tipPacijenta);
    }

    public TipPacijenta pretraziTipPacijenta(TipPacijenta tipPacijenta) throws Exception {
        return (TipPacijenta) sendRequest(Operation.PRETRAZI_TIP_PACIJENTA, tipPacijenta);
    }

    public void ubaciSpecijalizacije(Dermatolog dermatolog) throws Exception {
        sendRequest(
                Operation.UBACI_SPECIJALIZACIJE,
                dermatolog
        );
    }

    @SuppressWarnings("unchecked")
    public List<Odo> vratiListuTipovaPacijenata(TipPacijenta kriterijum) throws Exception {
        return (List<Odo>) sendRequest(Operation.VRATI_LISTU_TIP_PACIJENTA, kriterijum);
    }

    public int kreirajRacun(Racun racun) throws Exception {
        return (Integer) sendRequest(Operation.KREIRAJ_RACUN, racun);
    }

    public void promeniRacun(Racun racun) throws Exception {
        sendRequest(Operation.PROMENI_RACUN, racun);
    }

    public void obrisiRacun(Racun racun) throws Exception {
        sendRequest(Operation.OBRISI_RACUN, racun);
    }

    public Racun pretraziRacun(Racun racun) throws Exception {
        return (Racun) sendRequest(Operation.PRETRAZI_RACUN, racun);
    }

    @SuppressWarnings("unchecked")
    public List<Odo> vratiListuRacuna(Racun kriterijum) throws Exception {
        return (List<Odo>) sendRequest(Operation.VRATI_LISTU_RACUN, kriterijum);
    }

    public void kreirajStavkuRacuna(StavkaRacuna stavka) throws Exception {
        sendRequest(Operation.KREIRAJ_STAVKU_RACUNA, stavka);
    }

    public void promeniStavkuRacuna(StavkaRacuna stavka) throws Exception {
        sendRequest(Operation.PROMENI_STAVKU_RACUNA, stavka);
    }

    public void obrisiStavkuRacuna(StavkaRacuna stavka) throws Exception {
        sendRequest(Operation.OBRISI_STAVKU_RACUNA, stavka);
    }

    @SuppressWarnings("unchecked")
    public List<Odo> vratiListuStavkiRacuna(StavkaRacuna kriterijum) throws Exception {
        return (List<Odo>) sendRequest(Operation.VRATI_LISTU_STAVKI_RACUNA, kriterijum);
    }

    public void kreirajDermatologSpecijalizaciju(DermatologSpecijalizacija veza) throws Exception {
        sendRequest(Operation.KREIRAJ_DERMATOLOG_SPECIJALIZACIJA, veza);
    }

    @SuppressWarnings("unchecked")
    public List<Odo> vratiListuDermatologSpecijalizacija(DermatologSpecijalizacija kriterijum) throws Exception {
        return (List<Odo>) sendRequest(Operation.VRATI_LISTU_DERMATOLOG_SPECIJALIZACIJA, kriterijum);
    }

    public Object sendRequest(Operation operation, Object argument) throws Exception {
        if (socket == null || sender == null || receiver == null) {
            throw new Exception("Klijent nije povezan sa serverom.");
        }
        Request request = new Request(operation, argument);
        sender.send(request);
        Response response = (Response) receiver.receive();
        if (response.getException() != null) {
            throw response.getException();
        }
        return response.getResult();
    }

    public void dodajUslugu(Usluga usluga) {

    }
}
