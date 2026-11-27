/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package test;

import controller.Controller;
import java.util.List;
import model.Odo;
import model.Specijalizacija;

public class TestSpecijalizacija {

    public static void main(String[] args) {

        try {

            // 1. DODAVANJE SPECIJALIZACIJE

            Specijalizacija novaSpecijalizacija = new Specijalizacija();
            novaSpecijalizacija.setNaziv("Test specijalizacija");

            int id = Controller.getInstance()
                    .kreirajSpecijalizaciju(novaSpecijalizacija);

            System.out.println(
                    "Specijalizacija dodata. ID: " + id
            );

            // 2. PRIKAZ SVIH SPECIJALIZACIJA

            List<Odo> lista = Controller.getInstance()
                    .vratiListuSpecijalizacija(new Specijalizacija());

            System.out.println("Sve specijalizacije:");

            for (Odo odo : lista) {

                Specijalizacija specijalizacija
                        = (Specijalizacija) odo;

                System.out.println(
                        specijalizacija.getIdSpecijalizacija()
                        + " - "
                        + specijalizacija.getNaziv()
                );
            }

        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
}
