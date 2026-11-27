/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package test;

import controller.Controller;
import model.Dermatolog;

public class TestLogin {

    public static void main(String[] args) {

        try {

            Dermatolog d = new Dermatolog();
            d.setKorisnickoIme("admin");   // upiši korisničko ime iz baze
            d.setLozinka("admin");         // upiši lozinku iz baze

            Dermatolog prijavljeni = Controller.getInstance().prijaviDermatologa(d);

            System.out.println("Prijava uspješna!");
            System.out.println(prijavljeni);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
