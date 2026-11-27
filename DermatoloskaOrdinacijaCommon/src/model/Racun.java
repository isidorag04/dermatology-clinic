/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.io.Serializable;
import java.sql.ResultSet;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Racun implements Odo, Serializable {

    private int idRacun;
    private LocalDate datum;
    private double ukupanIznos;
    private Pacijent pacijent;
    private Dermatolog dermatolog;

    private List<StavkaRacuna> stavkeRacuna;

    private String condition;

    public Racun() {
        stavkeRacuna = new ArrayList<>();
    }

    public Racun(int idRacun, LocalDate datum,
            double ukupanIznos, Pacijent pacijent,
            Dermatolog dermatolog) {

        this.idRacun = idRacun;
        this.datum = datum;
        this.ukupanIznos = ukupanIznos;
        this.pacijent = pacijent;
        this.dermatolog = dermatolog;
        this.stavkeRacuna = new ArrayList<>();
    }

    public int getIdRacun() {
        return idRacun;
    }

    public void setIdRacun(int idRacun) {
        this.idRacun = idRacun;
    }

    public LocalDate getDatum() {
        return datum;
    }

    public void setDatum(LocalDate datum) {
        this.datum = datum;
    }

    public double getUkupanIznos() {
        return ukupanIznos;
    }

    public void setUkupanIznos(double ukupanIznos) {
        this.ukupanIznos = ukupanIznos;
    }

    public Pacijent pretraziPacijenta() {
        return pacijent;
    }

    public void setPacijent(Pacijent pacijent) {
        this.pacijent = pacijent;
    }

    public Dermatolog pretraziDermatologa() {
        return dermatolog;
    }

    public void setDermatolog(Dermatolog dermatolog) {
        this.dermatolog = dermatolog;
    }

    public List<StavkaRacuna> getStavkeRacuna() {
        return stavkeRacuna;
    }

    public void setStavkeRacuna(
            List<StavkaRacuna> stavkeRacuna) {
        this.stavkeRacuna = stavkeRacuna;
    }

    public String getCondition() {
        return condition;
    }

    public void setCondition(String condition) {
        this.condition = condition;
    }

    public void dodajStavku(StavkaRacuna stavka) {
        stavkeRacuna.add(stavka);
        izracunajUkupanIznos();
    }

    public void obrisiStavku(StavkaRacuna stavka) {
        stavkeRacuna.remove(stavka);
        izracunajUkupanIznos();
    }

    public void izracunajUkupanIznos() {

        ukupanIznos = 0;

        for (StavkaRacuna stavka : stavkeRacuna) {
            ukupanIznos += stavka.getIznos();
        }
    }

    @Override
    public String toString() {
        return "Račun " + idRacun;
    }

    @Override
    public String getTableName() {
        return "racun";
    }

    @Override
    public List<Odo> getList(ResultSet rs) throws Exception {

        List<Odo> lista = new ArrayList<>();

        while (rs.next()) {

            Pacijent pacijent = new Pacijent();

            pacijent.setIdPacijent(
                    rs.getInt("pacijent.idPacijent")
            );

            pacijent.setIme(
                    rs.getString("pacijent.ime")
            );

            pacijent.setPrezime(
                    rs.getString("pacijent.prezime")
            );

            Dermatolog dermatolog = new Dermatolog();

            dermatolog.setIdDermatolog(
                    rs.getInt("dermatolog.idDermatolog")
            );

            dermatolog.setIme(
                    rs.getString("dermatolog.ime")
            );

            dermatolog.setPrezime(
                    rs.getString("dermatolog.prezime")
            );

            Racun racun = new Racun(
                    rs.getInt("racun.idRacun"),
                    rs.getDate("racun.datum").toLocalDate(),
                    rs.getDouble("racun.ukupanIznos"),
                    pacijent,
                    dermatolog
            );

            lista.add(racun);
        }

        return lista;
    }

    @Override
    public String getColumnForInsert() {
        return "datum, ukupanIznos, pacijent, dermatolog";
    }

    @Override
    public String getValueForInsert() {
        return "'" + datum + "', "
                + ukupanIznos + ", "
                + pacijent.getIdPacijent() + ", "
                + dermatolog.getIdDermatolog();
    }

    @Override
    public String getGeneretedKey() {
        return "racun.idRacun=" + idRacun;
    }

    @Override
    public Odo getObject(ResultSet rs) throws Exception {

        if (rs.next()) {

            Pacijent pacijent = new Pacijent();

            pacijent.setIdPacijent(
                    rs.getInt("pacijent.idPacijent")
            );

            pacijent.setIme(
                    rs.getString("pacijent.ime")
            );

            pacijent.setPrezime(
                    rs.getString("pacijent.prezime")
            );

            Dermatolog dermatolog = new Dermatolog();

            dermatolog.setIdDermatolog(
                    rs.getInt("dermatolog.idDermatolog")
            );

            dermatolog.setIme(
                    rs.getString("dermatolog.ime")
            );

            dermatolog.setPrezime(
                    rs.getString("dermatolog.prezime")
            );

            return new Racun(
                    rs.getInt("racun.idRacun"),
                    rs.getDate("racun.datum").toLocalDate(),
                    rs.getDouble("racun.ukupanIznos"),
                    pacijent,
                    dermatolog
            );
        }

        return null;
    }

    @Override
    public String getValueForUpdate() {
        return "datum='" + datum
                + "', ukupanIznos=" + ukupanIznos
                + ", pacijent=" + pacijent.getIdPacijent()
                + ", dermatolog=" + dermatolog.getIdDermatolog();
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
            idRacun,
            datum,
            pacijent,
            dermatolog,
            ukupanIznos
        };
    }

    @Override
    public String join() {
        return " JOIN pacijent ON "
                + "pacijent.idPacijent=racun.pacijent"
                + " JOIN dermatolog ON "
                + "dermatolog.idDermatolog=racun.dermatolog";
    }

    @Override
    public String[] getColumnName() {
        return new String[]{
            "Broj računa",
            "Datum",
            "Pacijent",
            "Dermatolog",
            "Ukupan iznos"
        };
    }

    @Override
    public String getWhereRb() {
        return "racun.idRacun=" + idRacun;
    }

    public void setCondition(Pacijent pacijent) {
        condition = " WHERE racun.pacijent="
                + pacijent.getIdPacijent();
    }

    public void setCondition(Dermatolog dermatolog) {
        condition = " WHERE racun.dermatolog="
                + dermatolog.getIdDermatolog();
    }
}
