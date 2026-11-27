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

public class DermatologSpecijalizacija implements Odo, Serializable {

    private Dermatolog dermatolog;
    private Specijalizacija specijalizacija;
    private LocalDate datumSticanja;
    private String condition;

    public DermatologSpecijalizacija() {
    }

    public DermatologSpecijalizacija(
            Dermatolog dermatolog,
            Specijalizacija specijalizacija,
            LocalDate datumSticanja) {

        this.dermatolog = dermatolog;
        this.specijalizacija = specijalizacija;
        this.datumSticanja = datumSticanja;
    }

    public Dermatolog pretraziDermatologa() {
        return dermatolog;
    }

    public void setDermatolog(Dermatolog dermatolog) {
        this.dermatolog = dermatolog;
    }

    public Specijalizacija getSpecijalizacija() {
        return specijalizacija;
    }

    public void setSpecijalizacija(Specijalizacija specijalizacija) {
        this.specijalizacija = specijalizacija;
    }

    public LocalDate getDatumSticanja() {
        return datumSticanja;
    }

    public void setDatumSticanja(LocalDate datumSticanja) {
        this.datumSticanja = datumSticanja;
    }

    public String getCondition() {
        return condition;
    }

    public void setCondition(String condition) {
        this.condition = condition;
    }

    @Override
    public String toString() {
        return dermatolog + " - " + specijalizacija;
    }

    @Override
    public String getTableName() {
        return "dermatolog_specijalizacija";
    }

    @Override
    public List<Odo> getList(ResultSet rs) throws Exception {

        List<Odo> lista = new ArrayList<>();

        while (rs.next()) {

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

            dermatolog.setKorisnickoIme(
                    rs.getString("dermatolog.korisnickoIme")
            );

            dermatolog.setLozinka(
                    rs.getString("dermatolog.lozinka")
            );

            Specijalizacija specijalizacija
                    = new Specijalizacija();

            specijalizacija.setIdSpecijalizacija(
                    rs.getInt("specijalizacija.idSpecijalizacija")
            );

            specijalizacija.setNaziv(
                    rs.getString("specijalizacija.naziv")
            );

            specijalizacija.setNivo(
                    rs.getString("specijalizacija.nivo")
            );

            LocalDate datumSticanja
                    = rs.getDate(
                            "dermatolog_specijalizacija.datumSticanja"
                    ).toLocalDate();

            DermatologSpecijalizacija ds
                    = new DermatologSpecijalizacija(
                            dermatolog,
                            specijalizacija,
                            datumSticanja
                    );

            lista.add(ds);
        }

        return lista;
    }

    @Override
    public String getColumnForInsert() {
        return "dermatolog, specijalizacija, datumSticanja";
    }

    @Override
    public String getValueForInsert() {
        return dermatolog.getIdDermatolog()
                + ", "
                + specijalizacija.getIdSpecijalizacija()
                + ", '"
                + datumSticanja
                + "'";
    }

    @Override
    public String getGeneretedKey() {
        return "dermatolog_specijalizacija.dermatolog="
                + dermatolog.getIdDermatolog()
                + " AND dermatolog_specijalizacija.specijalizacija="
                + specijalizacija.getIdSpecijalizacija();
    }

    @Override
    public Odo getObject(ResultSet rs) throws Exception {
        return null;
    }

    @Override
    public String getValueForUpdate() {
        return "datumSticanja='" + datumSticanja + "'";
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
            dermatolog,
            specijalizacija,
            datumSticanja
        };
    }

    @Override
    public String join() {
        return " JOIN dermatolog ON "
                + "dermatolog.idDermatolog="
                + "dermatolog_specijalizacija.dermatolog"
                + " JOIN specijalizacija ON "
                + "specijalizacija.idSpecijalizacija="
                + "dermatolog_specijalizacija.specijalizacija";
    }

    @Override
    public String[] getColumnName() {
        return new String[]{
            "Dermatolog",
            "Specijalizacija",
            "Datum sticanja"
        };
    }

    @Override
    public String getWhereRb() {
        return condition;
    }

    public void setCondition(Dermatolog dermatolog) {
        condition = " WHERE dermatolog_specijalizacija.dermatolog="
                + dermatolog.getIdDermatolog();
    }

    public void setCondition(Specijalizacija specijalizacija) {
        condition = " WHERE dermatolog_specijalizacija.specijalizacija="
                + specijalizacija.getIdSpecijalizacija();
    }
}
