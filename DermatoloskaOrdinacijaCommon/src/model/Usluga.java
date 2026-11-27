package model;

import java.io.Serializable;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class Usluga implements Serializable, Odo {

    private int idUsluga;
    private String naziv;
    private String opis;
    private double cijena;
    private String condition;

    public Usluga() {
    }

    public Usluga(String naziv, double cijena) {
        this.naziv = naziv;
        this.cijena = cijena;
    }

    public Usluga(int idUsluga, String naziv, double cijena) {
        this.idUsluga = idUsluga;
        this.naziv = naziv;
        this.cijena = cijena;
    }

    public Usluga(String naziv, String opis, double cijena) {
        this.naziv = naziv;
        this.opis = opis;
        this.cijena = cijena;
    }

    public Usluga(int idUsluga, String naziv, String opis, double cijena) {
        this.idUsluga = idUsluga;
        this.naziv = naziv;
        this.opis = opis;
        this.cijena = cijena;
    }

    public int getIdUsluga() {
        return idUsluga;
    }

    public void setIdUsluga(int idUsluga) {
        this.idUsluga = idUsluga;
    }

    public String getNaziv() {
        return naziv;
    }

    public void setNaziv(String naziv) {
        this.naziv = naziv;
    }

    public String getOpis() {
        return opis;
    }

    public void setOpis(String opis) {
        this.opis = opis;
    }

    public double getCijena() {
        return cijena;
    }

    public void setCijena(double cijena) {
        this.cijena = cijena;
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
    public String getTableName() {
        return "usluga";
    }

    @Override
    public List<Odo> getList(ResultSet rs) throws Exception {

        List<Odo> lista = new ArrayList<>();

        while (rs.next()) {

            int id = rs.getInt("usluga.idUsluga");
            String naziv = rs.getString("usluga.naziv");
            String opis = rs.getString("usluga.opis");
            double cijena = rs.getDouble("usluga.cijena");

            Usluga usluga = new Usluga(
                    id,
                    naziv,
                    opis,
                    cijena
            );

            lista.add(usluga);
        }

        return lista;
    }

    @Override
    public String getColumnForInsert() {
        return "naziv, opis, cijena";
    }

    @Override
    public String getValueForInsert() {

        return "'" + naziv + "', '"
                + opis + "', "
                + cijena;
    }

    @Override
    public String getGeneretedKey() {
        return "usluga.idUsluga=" + idUsluga;
    }

    @Override
    public Odo getObject(ResultSet rs) throws Exception {

        if (rs.next()) {

            int id = rs.getInt("usluga.idUsluga");
            String naziv = rs.getString("usluga.naziv");
            String opis = rs.getString("usluga.opis");
            double cijena = rs.getDouble("usluga.cijena");

            return new Usluga(
                    id,
                    naziv,
                    opis,
                    cijena
            );
        }

        return null;
    }

    @Override
    public String getValueForUpdate() {

        return "naziv='" + naziv
                + "', opis='" + opis
                + "', cijena=" + cijena;
    }

    @Override
    public String getWhere() {

        if (condition != null) {
            return " WHERE usluga.naziv LIKE '%"
                    + condition + "%'";
        }

        return "";
    }

    @Override
    public Object[] getObjectArray() {

        Object[] niz = {
            naziv,
            opis,
            cijena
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
            "Opis",
            "Cijena"
        };

        return kolone;
    }

    @Override
    public String getWhereRb() {
        return condition;
    }
}
