/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package test;

import controller.Controller;
import java.time.LocalDate;
import java.util.List;
import model.Dermatolog;
import model.Odo;
import model.Pacijent;
import model.Racun;

public class TestRacun {

    public static void main(String[] args) {

        try {

            // Pacijent mora već postojati u bazi
            Pacijent pacijent = new Pacijent();
            pacijent.setIdPacijent(2);

            // Dermatolog mora već postojati u bazi
            Dermatolog dermatolog = new Dermatolog();
            dermatolog.setIdDermatolog(1);

            // Kreiranje računa
            Racun racun = new Racun();

            // Današnji datum
            racun.setDatum(LocalDate.now());

            racun.setUkupanIznos(100.0);
            racun.setPacijent(pacijent);
            racun.setDermatolog(dermatolog);

            // Dodavanje računa
            int id = Controller.getInstance().kreirajRacun(racun);

            System.out.println("Račun dodat. ID: " + id);

            // Prikaz svih računa
            List<Odo> lista = Controller.getInstance()
                    .vratiListuRacuna(new Racun());

            System.out.println("Svi računi:");

            for (Odo odo : lista) {

                Racun r = (Racun) odo;

                System.out.println(
                        "ID: " + r.getIdRacun()
                        + ", datum: " + r.getDatum()
                        + ", pacijent: " + r.pretraziPacijenta().getIme()
                        + " " + r.pretraziPacijenta().getPrezime()
                        + ", dermatolog: " + r.pretraziDermatologa().getIme()
                        + " " + r.pretraziDermatologa().getPrezime()
                        + ", ukupan iznos: " + r.getUkupanIznos()
                );
            }

        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
}