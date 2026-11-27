/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package test;

import controller.ClientController;
import model.Dermatolog;

public class TestLogin {
    
    public static void main(String[] args) {

        try {
            Dermatolog dermatolog = new Dermatolog();

            dermatolog.setKorisnickoIme("admin");
            dermatolog.setLozinka("admin");

            Dermatolog prijavljeni =
                    new ClientController().prijaviDermatologa(dermatolog);

            if (prijavljeni != null) {
                System.out.println(
                        "Uspješno prijavljen dermatolog: "
                        + prijavljeni.getIme()
                        + " "
                        + prijavljeni.getPrezime()
                );
            } else {
                System.out.println("Pogrešni podaci za prijavu.");
            }

        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
}
