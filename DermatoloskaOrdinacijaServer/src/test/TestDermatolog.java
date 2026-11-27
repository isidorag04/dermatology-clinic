/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package test;

import controller.Controller;
import java.util.List;
import model.Dermatolog;
import model.Odo;

public class TestDermatolog {

    public static void main(String[] args) {

        try {

            // 1. Dodavanje dermatologa
            Dermatolog d = new Dermatolog();
            d.setIme("Marko");
            d.setPrezime("Marković");
            d.setKorisnickoIme("marko");
            d.setLozinka("123");

            int id = Controller.getInstance().kreirajDermatologa(d);

            System.out.println("Dermatolog dodat. ID: " + id);

            // 2. Prikaz svih dermatologa
            List<Odo> lista = Controller.getInstance()
                    .vratiListuDermatologa(new Dermatolog());

            System.out.println("Svi dermatolozi:");

            for (Odo odo : lista) {

                Dermatolog der = (Dermatolog) odo;

                System.out.println(
                        der.getIdDermatolog() + " - "
                        + der.getIme() + " "
                        + der.getPrezime()
                );
            }

        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
}
