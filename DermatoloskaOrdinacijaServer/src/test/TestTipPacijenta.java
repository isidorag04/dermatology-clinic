/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package test;

import controller.Controller;
import java.util.List;
import model.Odo;
import model.TipPacijenta;

public class TestTipPacijenta {

    public static void main(String[] args) {

        try {

            // 1. DODAVANJE TIPA PACIJENTA

            TipPacijenta noviTip = new TipPacijenta();
            noviTip.setNaziv("Test tip");

            int id = Controller.getInstance()
                    .kreirajTipPacijenta(noviTip);

            System.out.println(
                    "Tip pacijenta dodat. ID: " + id
            );

            // 2. PRIKAZ SVIH TIPOVA PACIJENTA

            List<Odo> lista = Controller.getInstance()
                    .vratiListuTipovaPacijenata(new TipPacijenta());

            System.out.println("Svi tipovi pacijenata:");

            for (Odo odo : lista) {

                TipPacijenta tip = (TipPacijenta) odo;

                System.out.println(
                        tip.getIdTipPacijenta()
                        + " - "
                        + tip.getNaziv()
                );
            }

        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
}
