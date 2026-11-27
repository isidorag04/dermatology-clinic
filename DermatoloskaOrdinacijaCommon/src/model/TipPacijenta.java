/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.io.Serializable;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class TipPacijenta implements Odo, Serializable {

    private int idTipPacijenta;
    private String naziv;
    private String condition;

    public TipPacijenta() {
    }

    public TipPacijenta(int idTipPacijenta, String naziv) {
        this.idTipPacijenta = idTipPacijenta;
        this.naziv = naziv;
    }

    public TipPacijenta(String naziv) {
        this.naziv = naziv;
    }

    public int getIdTipPacijenta() {
        return idTipPacijenta;
    }

    public void setIdTipPacijenta(int idTipPacijenta) {
        this.idTipPacijenta = idTipPacijenta;
    }

    public String getNaziv() {
        return naziv;
    }

    public void setNaziv(String naziv) {
        this.naziv = naziv;
    }

    public String getCondition() {
        return condition;
    }

    public void setCondition(String condition) {
        this.condition = condition;
    }

    @Override
    public String toString() {
        return naziv;
    }

    @Override
    public int hashCode() {
        int hash = 7;
        return hash;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }

        if (obj == null) {
            return false;
        }

        if (getClass() != obj.getClass()) {
            return false;
        }

        final TipPacijenta other = (TipPacijenta) obj;

        return this.idTipPacijenta == other.idTipPacijenta;
    }

    @Override
    public String getTableName() {
        return "tip_pacijenta";
    }

    @Override
    public List<Odo> getList(ResultSet rs) throws Exception {
        List<Odo> lista = new ArrayList<>();

        while (rs.next()) {
            int id = rs.getInt("tip_pacijenta.idTipPacijenta");
            String naziv = rs.getString("tip_pacijenta.naziv");

            TipPacijenta tipPacijenta = new TipPacijenta(id, naziv);
            lista.add(tipPacijenta);
        }

        return lista;
    }

    @Override
    public String getColumnForInsert() {
        return "naziv";
    }

    @Override
    public String getValueForInsert() {
        return "'" + naziv + "'";
    }

    @Override
    public String getGeneretedKey() {
        return "tip_pacijenta.idTipPacijenta=" + idTipPacijenta;
    }

    @Override
    public Odo getObject(ResultSet rs) throws Exception {
        if (rs.next()) {
            int id = rs.getInt("tip_pacijenta.idTipPacijenta");
            String naziv = rs.getString("tip_pacijenta.naziv");

            return new TipPacijenta(id, naziv);
        }

        return null;
    }

    @Override
    public String getValueForUpdate() {
        return "naziv='" + naziv + "'";
    }

    @Override
    public String getWhere() {
        if (condition != null) {
            return " WHERE naziv LIKE '%" + condition + "%'";
        }

        return "";
    }

    @Override
    public Object[] getObjectArray() {
        Object[] objekti = {naziv};
        return objekti;
    }

    @Override
    public String join() {
        return " ";
    }

    @Override
    public String[] getColumnName() {
        String[] naziviKolona = {"Naziv"};
        return naziviKolona;
    }

    @Override
    public String getWhereRb() {
        return "tip_pacijenta.idTipPacijenta=" + idTipPacijenta;
    }
}