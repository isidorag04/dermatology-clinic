/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.io.Serializable;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class StavkaRacuna implements Odo, Serializable {

    private int redniBroj;
    private Racun racun;
    private Usluga usluga;
    private int kolicina;
    private double cijena;
    private double iznos;
    private String condition;

    public StavkaRacuna() {
    }

    public StavkaRacuna(int redniBroj, Racun racun,
                        Usluga usluga, int kolicina,
                        double cijena) {

        this.redniBroj = redniBroj;
        this.racun = racun;
        this.usluga = usluga;
        this.kolicina = kolicina;
        this.cijena = cijena;

        izracunajIznos();
    }

    public int getRedniBroj() {
        return redniBroj;
    }

    public void setRedniBroj(int redniBroj) {
        this.redniBroj = redniBroj;
    }

    public Racun pretraziRacun() {
        return racun;
    }

    public void setRacun(Racun racun) {
        this.racun = racun;
    }

    public Usluga pretraziUslugu() {
        return usluga;
    }

    public void setUsluga(Usluga usluga) {
        this.usluga = usluga;
    }

    public int getKolicina() {
        return kolicina;
    }

    public void setKolicina(int kolicina) {
        this.kolicina = kolicina;
        izracunajIznos();
    }

    public double getCijena() {
        return cijena;
    }

    public void setCijena(double cijena) {
        this.cijena = cijena;
        izracunajIznos();
    }

    public double getIznos() {
        return iznos;
    }

    public void setIznos(double iznos) {
        this.iznos = iznos;
    }

    public String getCondition() {
        return condition;
    }

    public void setCondition(String condition) {
        this.condition = condition;
    }

    public void izracunajIznos() {
        iznos = kolicina * cijena;
    }

    @Override
    public String toString() {
        return redniBroj + ". " + usluga;
    }

    @Override
    public String getTableName() {
        return "stavka_racuna";
    }

    @Override
    public List<Odo> getList(ResultSet rs) throws Exception {

        List<Odo> lista = new ArrayList<>();

        while (rs.next()) {

            Racun racun = new Racun();
            racun.setIdRacun(
                    rs.getInt("stavka_racuna.racun")
            );

            Usluga usluga = new Usluga();

            usluga.setIdUsluga(
                    rs.getInt("usluga.idUsluga")
            );

            usluga.setNaziv(
                    rs.getString("usluga.naziv")
            );

            usluga.setCijena(
                    rs.getDouble("usluga.cijena")
            );

            StavkaRacuna stavka = new StavkaRacuna(
                    rs.getInt("stavka_racuna.redniBroj"),
                    racun,
                    usluga,
                    rs.getInt("stavka_racuna.kolicina"),
                    rs.getDouble("stavka_racuna.cijena")
            );

            stavka.setIznos(
                    rs.getDouble("stavka_racuna.iznos")
            );

            lista.add(stavka);
        }

        return lista;
    }

    @Override
    public String getColumnForInsert() {
        return "redniBroj, racun, usluga, kolicina, cijena, iznos";
    }

    @Override
    public String getValueForInsert() {
        return redniBroj + ", "
                + racun.getIdRacun() + ", "
                + usluga.getIdUsluga() + ", "
                + kolicina + ", "
                + cijena + ", "
                + iznos;
    }

    @Override
    public String getGeneretedKey() {
        return "stavka_racuna.racun="
                + racun.getIdRacun()
                + " AND stavka_racuna.redniBroj="
                + redniBroj;
    }

    @Override
    public Odo getObject(ResultSet rs) throws Exception {

        if (rs.next()) {

            Racun racun = new Racun();
            racun.setIdRacun(
                    rs.getInt("stavka_racuna.racun")
            );

            Usluga usluga = new Usluga();

            usluga.setIdUsluga(
                    rs.getInt("usluga.idUsluga")
            );

            usluga.setNaziv(
                    rs.getString("usluga.naziv")
            );

            usluga.setCijena(
                    rs.getDouble("usluga.cijena")
            );

            StavkaRacuna stavka = new StavkaRacuna(
                    rs.getInt("stavka_racuna.redniBroj"),
                    racun,
                    usluga,
                    rs.getInt("stavka_racuna.kolicina"),
                    rs.getDouble("stavka_racuna.cijena")
            );

            stavka.setIznos(
                    rs.getDouble("stavka_racuna.iznos")
            );

            return stavka;
        }

        return null;
    }

    @Override
    public String getValueForUpdate() {
        return "usluga=" + usluga.getIdUsluga()
                + ", kolicina=" + kolicina
                + ", cijena=" + cijena
                + ", iznos=" + iznos;
    }

    @Override
    public String getWhere() {

        if (condition == null) {
            return "";
        }

        return condition;
    }

    @Override
    public Object[] getObjectArray() {
        return new Object[]{
            redniBroj,
            usluga,
            kolicina,
            cijena,
            iznos
        };
    }

    @Override
    public String join() {
        return " JOIN usluga ON "
                + "usluga.idUsluga="
                + "stavka_racuna.usluga";
    }

    @Override
    public String[] getColumnName() {
        return new String[]{
            "Redni broj",
            "Usluga",
            "Količina",
            "Cijena",
            "Iznos"
        };
    }

    @Override
    public String getWhereRb() {
        return "stavka_racuna.redniBroj=" + redniBroj;
    }

    public void setCondition(Racun racun) {
        condition = " WHERE stavka_racuna.racun="
                + racun.getIdRacun();
    }
}
