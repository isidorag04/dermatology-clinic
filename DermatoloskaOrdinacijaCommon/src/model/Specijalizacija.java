package model;

import java.io.Serializable;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

public class Specijalizacija implements Serializable, Odo {

    private int idSpecijalizacija;
    private String naziv;
    private String nivo;
    private String condition;

    public Specijalizacija() {
    }

    public Specijalizacija(int idSpecijalizacija, String naziv, String nivo) {
        this.idSpecijalizacija = idSpecijalizacija;
        this.naziv = naziv;
        this.nivo = nivo;
    }

    public Specijalizacija(String naziv, String nivo) {
        this.naziv = naziv;
        this.nivo = nivo;
    }

    Specijalizacija(ResultSet rs) {
        try {
            idSpecijalizacija
                    = rs.getInt("specijalizacija.idSpecijalizacija");

            naziv
                    = rs.getString("specijalizacija.naziv");

            nivo
                    = rs.getString("specijalizacija.nivo");

        } catch (SQLException ex) {
            Logger.getLogger(Specijalizacija.class.getName())
                    .log(Level.SEVERE, null, ex);
        }
    }

    public int getIdSpecijalizacija() {
        return idSpecijalizacija;
    }

    public void setIdSpecijalizacija(int idSpecijalizacija) {
        this.idSpecijalizacija = idSpecijalizacija;
    }

    public String getNaziv() {
        return naziv;
    }

    public void setNaziv(String naziv) {
        this.naziv = naziv;
    }

    public String getNivo() {
        return nivo;
    }

    public void setNivo(String nivo) {
        this.nivo = nivo;
    }

    public String getCondition() {
        return condition;
    }

    public void setCondition(String condition) {
        this.condition = condition;
    }

    @Override
    public String toString() {
        return naziv + " - " + nivo;
    }

    @Override
    public String getTableName() {
        return "specijalizacija";
    }

    @Override
    public List<Odo> getList(ResultSet rs) throws Exception {

        List<Odo> lista = new ArrayList<>();

        while (rs.next()) {

            int id = rs.getInt(
                    "specijalizacija.idSpecijalizacija"
            );

            String naziv = rs.getString(
                    "specijalizacija.naziv"
            );

            String nivo = rs.getString(
                    "specijalizacija.nivo"
            );

            Specijalizacija specijalizacija
                    = new Specijalizacija(
                            id,
                            naziv,
                            nivo
                    );

            lista.add(specijalizacija);
        }

        return lista;
    }

    @Override
    public String getColumnForInsert() {
        return "naziv, nivo";
    }

    @Override
    public String getValueForInsert() {
        return "'" + naziv + "', '"
                + nivo + "'";
    }

    @Override
    public String getGeneretedKey() {
        return "specijalizacija.idSpecijalizacija="
                + idSpecijalizacija;
    }

    @Override
    public Odo getObject(ResultSet rs) throws Exception {

        if (rs.next()) {

            int id = rs.getInt(
                    "specijalizacija.idSpecijalizacija"
            );

            String naziv = rs.getString(
                    "specijalizacija.naziv"
            );

            String nivo = rs.getString(
                    "specijalizacija.nivo"
            );

            return new Specijalizacija(
                    id,
                    naziv,
                    nivo
            );
        }

        return null;
    }

    @Override
    public String getValueForUpdate() {
        return "naziv='" + naziv
                + "', nivo='" + nivo + "'";
    }

    @Override
    public String getWhere() {

        if (condition != null) {
            return " WHERE specijalizacija.naziv LIKE '%"
                    + condition
                    + "%' OR specijalizacija.nivo LIKE '%"
                    + condition + "%'";
        }

        return "";
    }

    @Override
    public Object[] getObjectArray() {
        Object[] niz = {
            naziv,
            nivo
        };

        return niz;
    }

    @Override
    public String join() {
        return "";
    }

    @Override
    public String[] getColumnName() {
        String[] kolone = {
            "Naziv",
            "Nivo"
        };

        return kolone;
    }

    @Override
    public String getWhereRb() {
        return "specijalizacija.idSpecijalizacija="
                + idSpecijalizacija;
    }
}
