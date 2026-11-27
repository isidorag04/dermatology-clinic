/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package test;

import controller.Controller;
import java.util.List;
import model.Odo;
import model.Pacijent;
import model.TipPacijenta;

public class TestOperacije {

    public static void main(String[] args) {

        try {

            // Tip pacijenta koji već postoji u bazi
            TipPacijenta tip = new TipPacijenta();
            tip.setIdTipPacijenta(1);

            // 1. DODAVANJE
            Pacijent pacijent = new Pacijent(
                    "Test",
                    "Pacijent",
                    "065111222",
                    tip
            );

            int id = Controller.getInstance().kreirajPacijenta(pacijent);

            System.out.println("Pacijent dodat. ID: " + id);

            // 2. PRIKAZ SVIH PACIJENATA
            List<Odo> pacijenti =
                    Controller.getInstance().vratiListuPacijenata(new Pacijent());

            System.out.println("Svi pacijenti:");

            for (Odo odo : pacijenti) {
                Pacijent p = (Pacijent) odo;
                System.out.println(
                        p.getIdPacijent() + " - "
                        + p.getIme() + " "
                        + p.getPrezime()
                );
            }

            // 3. PRONALAŽENJE PO ID-U
            Pacijent trazeni = new Pacijent();
            trazeni.setIdPacijent(id);

            Pacijent pronadjeni =
                    Controller.getInstance().pretraziPacijenta(trazeni);

            System.out.println("Pronađen: " + pronadjeni);

            // 4. IZMJENA
            pronadjeni.setIme("Izmijenjeno");
            pronadjeni.setPrezime("Prezime");
            pronadjeni.setBrojTelefona("066999888");
            pronadjeni.setTipPacijenta(tip);

            Controller.getInstance().promeniPacijenta(pronadjeni);

            System.out.println("Pacijent izmijenjen.");

            // 5. BRISANJE
            Controller.getInstance().obrisiPacijenta(pronadjeni);

            System.out.println("Pacijent obrisan.");

        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
}
