package thread;

import communication.*;
import controller.Controller;
import java.net.Socket;
import model.*;

public class ClientHandler extends Thread {

    private final Socket socket;
    private final Sender sender;
    private final Receiver receiver;

    public ClientHandler(Socket socket) {
        this.socket = socket;
        sender = new Sender(socket);
        receiver = new Receiver(socket);
    }

    @Override
    public void run() {
        while (!socket.isClosed()) {
            try {
                Request req = (Request) receiver.receive();
                sender.send(process(req));
            } catch (Exception ex) {
                try {
                    socket.close();
                } catch (Exception ignored) {
                }
                break;
            }
        }
    }

    private Response process(Request r) {
        Response response = new Response();
        try {
            Controller c = Controller.getInstance();
            Object a = r.getArgument();
            switch (r.getOperation()) {
                case PRIJAVI_DERMATOLOG ->
                    response.setResult(c.prijaviDermatologa((Dermatolog) a));
                case KREIRAJ_PACIJENT ->
                    response.setResult(c.kreirajPacijenta((Pacijent) a));
                case PROMENI_PACIJENT -> {
                    c.promeniPacijenta((Pacijent) a);
                    response.setResult(true);
                }
                case OBRISI_PACIJENT -> {
                    c.obrisiPacijenta((Pacijent) a);
                    response.setResult(true);
                }
                case VRATI_LISTU_PACIJENT ->
                    response.setResult(c.vratiListuPacijenata((Pacijent) a));
                case PRETRAZI_PACIJENT ->
                    response.setResult(c.pretraziPacijenta((Pacijent) a));
                case KREIRAJ_DERMATOLOG ->
                    response.setResult(c.kreirajDermatologa((Dermatolog) a));
                case PROMENI_DERMATOLOG -> {
                    c.promeniDermatologa((Dermatolog) a);
                    response.setResult(true);
                }
                case OBRISI_DERMATOLOG -> {
                    c.obrisiDermatologa((Dermatolog) a);
                    response.setResult(true);
                }
                case VRATI_LISTU_DERMATOLOG ->
                    response.setResult(c.vratiListuDermatologa((Dermatolog) a));
                case PRETRAZI_DERMATOLOG ->
                    response.setResult(c.pretraziDermatologa((Dermatolog) a));
                case KREIRAJ_USLUGU ->
                    response.setResult(c.kreirajUslugu((Usluga) a));
                case PROMENI_USLUGU -> {
                    c.promeniUslugu((Usluga) a);
                    response.setResult(true);
                }
                case OBRISI_USLUGU -> {
                    c.obrisiUslugu((Usluga) a);
                    response.setResult(true);
                }
                case VRATI_LISTU_USLUGA ->
                    response.setResult(c.vratiListuUsluga((Usluga) a));
                case PRETRAZI_USLUGU ->
                    response.setResult(c.pretraziUslugu((Usluga) a));
                case KREIRAJ_SPECIJALIZACIJU ->
                    response.setResult(c.kreirajSpecijalizaciju((Specijalizacija) a));
                case PROMENI_SPECIJALIZACIJU -> {
                    c.promeniSpecijalizaciju((Specijalizacija) a);
                    response.setResult(true);
                }
                case OBRISI_SPECIJALIZACIJU -> {
                    c.obrisiSpecijalizaciju((Specijalizacija) a);
                    response.setResult(true);
                }
                case PRETRAZI_SPECIJALIZACIJU ->
                    response.setResult(c.pretraziSpecijalizaciju((Specijalizacija) a));
                case VRATI_LISTU_SPECIJALIZACIJA ->
                    response.setResult(c.vratiListuSpecijalizacija((Specijalizacija) a));
                case KREIRAJ_TIP_PACIJENTA ->
                    response.setResult(c.kreirajTipPacijenta((TipPacijenta) a));
                case PROMENI_TIP_PACIJENTA -> {
                    c.promeniTipPacijenta((TipPacijenta) a);
                    response.setResult(true);
                }
                case OBRISI_TIP_PACIJENTA -> {
                    c.obrisiTipPacijenta((TipPacijenta) a);
                    response.setResult(true);
                }
                case PRETRAZI_TIP_PACIJENTA ->
                    response.setResult(c.pretraziTipPacijenta((TipPacijenta) a));
                case VRATI_LISTU_TIP_PACIJENTA ->
                    response.setResult(c.vratiListuTipovaPacijenata((TipPacijenta) a));
                case KREIRAJ_RACUN ->
                    response.setResult(c.kreirajRacun((Racun) a));
                case PROMENI_RACUN -> {
                    c.promeniRacun((Racun) a);
                    response.setResult(true);
                }
                case OBRISI_RACUN -> {
                    c.obrisiRacun((Racun) a);
                    response.setResult(true);
                }
                case VRATI_LISTU_RACUN ->
                    response.setResult(c.vratiListuRacuna((Racun) a));
                case PRETRAZI_RACUN ->
                    response.setResult(c.pretraziRacun((Racun) a));
                case KREIRAJ_STAVKU_RACUNA -> {
                    c.kreirajStavkuRacuna((StavkaRacuna) a);
                    response.setResult(true);
                }
                case PROMENI_STAVKU_RACUNA -> {
                    c.promeniStavkuRacuna((StavkaRacuna) a);
                    response.setResult(true);
                }
                case OBRISI_STAVKU_RACUNA -> {
                    c.obrisiStavkuRacuna((StavkaRacuna) a);
                    response.setResult(true);
                }
                case VRATI_LISTU_STAVKI_RACUNA ->
                    response.setResult(c.vratiListuStavkiRacuna((StavkaRacuna) a));
                case KREIRAJ_DERMATOLOG_SPECIJALIZACIJA -> {
                    c.kreirajDermatologSpecijalizaciju((DermatologSpecijalizacija) a);
                    response.setResult(true);
                }
                case UBACI_SPECIJALIZACIJE -> {
                    c.ubaciSpecijalizacije((Dermatolog) a);
                    response.setResult(true);
                }
                case VRATI_LISTU_DERMATOLOG_SPECIJALIZACIJA ->
                    response.setResult(c.vratiListuDermatologSpecijalizacija((DermatologSpecijalizacija) a));
                default ->
                    throw new Exception("Operacija nije podržana.");
            }
        } catch (Exception ex) {
            response.setException(ex);
        }
        return response;
    }
    
}
