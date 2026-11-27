/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package test;

import controller.Controller;
import java.util.List;
import model.Odo;
import model.Usluga;

public class TestUsluga {

    public static void main(String[] args) {

        try {

            // DODAVANJE
            Usluga nova = new Usluga();
            nova.setNaziv("Test tretman");
            nova.setCijena(50.0);

            int id = Controller.getInstance().kreirajUslugu(nova);

            System.out.println("Usluga dodata. ID: " + id);

            // PRIKAZ SVIH
            List<Odo> lista =
                    Controller.getInstance().vratiListuUsluga(new Usluga());

            System.out.println("Sve usluge:");

            for (Odo odo : lista) {

                Usluga u = (Usluga) odo;

                System.out.println(
                        u.getIdUsluga() + " - "
                        + u.getNaziv() + " - "
                        + u.getCijena()
                );
            }

            // PRONALAZAK PO ID-U
            Usluga trazena = new Usluga();
            trazena.setIdUsluga(id);

            Usluga pronadjena =
                    Controller.getInstance().pretraziUslugu(trazena);

            System.out.println("Pronađena usluga:");
            System.out.println(pronadjena);

            // IZMJENA
            pronadjena.setNaziv("Izmijenjeni tretman");
            pronadjena.setCijena(75.0);

            Controller.getInstance().promeniUslugu(pronadjena);

            System.out.println("Usluga izmijenjena.");

            // BRISANJE
            Controller.getInstance().obrisiUslugu(pronadjena);

            System.out.println("Usluga obrisana.");

        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
}
