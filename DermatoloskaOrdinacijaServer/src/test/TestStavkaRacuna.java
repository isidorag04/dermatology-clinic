/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package test;

import controller.Controller;
import java.util.List;
import model.Odo;
import model.Racun;
import model.StavkaRacuna;
import model.Usluga;

public class TestStavkaRacuna {

    public static void main(String[] args) {

        try {

            // 1. Postojeći račun iz baze
            Racun racun = new Racun();
            racun.setIdRacun(3);

            // 2. Postojeća usluga iz baze
            Usluga usluga = new Usluga();
            usluga.setIdUsluga(2);

            // 3. Kreiranje stavke računa
            StavkaRacuna stavka = new StavkaRacuna();

            stavka.setRedniBroj(1);
            stavka.setRacun(racun);
            stavka.setUsluga(usluga);
            stavka.setKolicina(2);
            stavka.setCijena(50.0);

            // iznos se automatski računa:
            // 2 * 50 = 100
            System.out.println(
                    "Iznos stavke: " + stavka.getIznos()
            );

            // 4. Dodavanje stavke
            Controller.getInstance().kreirajStavkuRacuna(stavka);

            System.out.println("Stavka računa dodata.");

            // 5. Prikaz stavki za određeni račun
            StavkaRacuna uslov = new StavkaRacuna();
            uslov.setCondition(racun);

            List<Odo> lista = Controller.getInstance()
                    .vratiListuStavkiRacuna(uslov);

            System.out.println("Stavke računa:");

            for (Odo odo : lista) {

                StavkaRacuna s = (StavkaRacuna) odo;

                System.out.println(
                        "Redni broj: " + s.getRedniBroj()
                        + ", usluga: " + s.pretraziUslugu().getNaziv()
                        + ", količina: " + s.getKolicina()
                        + ", cijena: " + s.getCijena()
                        + ", iznos: " + s.getIznos()
                );
            }

        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
}
