package model;

import java.io.Serializable;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Dermatolog implements Odo, Serializable {

    private int idDermatolog;
    private String ime;
    private String prezime;
    private String korisnickoIme;
    private String lozinka;

    // NOVI ATRIBUTI
    private String kontaktTelefon;
    private String email;

    private List<DermatologSpecijalizacija> specijalizacije;

    private String condition;

    public Dermatolog() {
    }

    public Dermatolog(int idDermatolog, String ime, String prezime,
            String korisnickoIme, String lozinka) {

        this.idDermatolog = idDermatolog;
        this.ime = ime;
        this.prezime = prezime;
        this.korisnickoIme = korisnickoIme;
        this.lozinka = lozinka;
    }

    public Dermatolog(int idDermatolog,
            String ime,
            String prezime,
            String korisnickoIme,
            String lozinka,
            String kontaktTelefon,
            String email) {

        this.idDermatolog = idDermatolog;
        this.ime = ime;
        this.prezime = prezime;
        this.korisnickoIme = korisnickoIme;
        this.lozinka = lozinka;
        this.kontaktTelefon = kontaktTelefon;
        this.email = email;
    }

    // KONSTRUKTOR ZA LOGIN OSTAVLJAMO
    public Dermatolog(String korisnickoIme, String lozinka) {
        this.korisnickoIme = korisnickoIme;
        this.lozinka = lozinka;
    }

    public int getIdDermatolog() {
        return idDermatolog;
    }

    public void setIdDermatolog(int idDermatolog) {
        this.idDermatolog = idDermatolog;
    }

    public String getIme() {
        return ime;
    }

    public void setIme(String ime) {
        this.ime = ime;
    }

    public String getPrezime() {
        return prezime;
    }

    public void setPrezime(String prezime) {
        this.prezime = prezime;
    }

    public String getKorisnickoIme() {
        return korisnickoIme;
    }

    public void setKorisnickoIme(String korisnickoIme) {
        this.korisnickoIme = korisnickoIme;
    }

    public String getLozinka() {
        return lozinka;
    }

    public void setLozinka(String lozinka) {
        this.lozinka = lozinka;
    }

    // NOVI GETTERI I SETTERI
    public String getKontaktTelefon() {
        return kontaktTelefon;
    }

    public void setKontaktTelefon(String kontaktTelefon) {
        this.kontaktTelefon = kontaktTelefon;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public List<DermatologSpecijalizacija> getSpecijalizacije() {
        return specijalizacije;
    }

    public void setSpecijalizacije(
            List<DermatologSpecijalizacija> specijalizacije) {

        this.specijalizacije = specijalizacije;
    }

    public String getCondition() {
        return condition;
    }

    public void setCondition(String condition) {
        this.condition = condition;
    }

    @Override
    public String toString() {
        return ime + " " + prezime;
    }

    @Override
    public int hashCode() {
        return Objects.hash(korisnickoIme, lozinka);
    }

    @Override
    public boolean equals(Object obj) {

        if (this == obj) {
            return true;
        }

        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }

        Dermatolog other = (Dermatolog) obj;

        return Objects.equals(korisnickoIme, other.korisnickoIme)
                && Objects.equals(lozinka, other.lozinka);
    }

    @Override
    public String getTableName() {
        return "dermatolog";
    }

    @Override
    public List<Odo> getList(ResultSet rs) throws Exception {

        List<Odo> lista = new ArrayList<>();

        while (rs.next()) {

            int id
                    = rs.getInt("dermatolog.idDermatolog");

            String ime
                    = rs.getString("dermatolog.ime");

            String prezime
                    = rs.getString("dermatolog.prezime");

            String korisnickoIme
                    = rs.getString("dermatolog.korisnickoIme");

            String lozinka
                    = rs.getString("dermatolog.lozinka");

            // NOVI ATRIBUTI
            String kontaktTelefon
                    = rs.getString("dermatolog.kontaktTelefon");

            String email
                    = rs.getString("dermatolog.email");

            Dermatolog dermatolog = new Dermatolog(
                    id,
                    ime,
                    prezime,
                    korisnickoIme,
                    lozinka,
                    kontaktTelefon,
                    email
            );

            lista.add(dermatolog);
        }

        return lista;
    }

    @Override
    public String getColumnForInsert() {

        return "ime, prezime, korisnickoIme, lozinka, "
                + "kontaktTelefon, email";
    }

    @Override
    public String getValueForInsert() {

        return "'" + ime + "', '"
                + prezime + "', '"
                + korisnickoIme + "', '"
                + lozinka + "', '"
                + kontaktTelefon + "', '"
                + email + "'";
    }

    @Override
    public String getGeneretedKey() {

        return "dermatolog.idDermatolog=" + idDermatolog;
    }

    @Override
    public Odo getObject(ResultSet rs) throws Exception {

        if (rs.next()) {

            int id
                    = rs.getInt("dermatolog.idDermatolog");

            String ime
                    = rs.getString("dermatolog.ime");

            String prezime
                    = rs.getString("dermatolog.prezime");

            String korisnickoIme
                    = rs.getString("dermatolog.korisnickoIme");

            String lozinka
                    = rs.getString("dermatolog.lozinka");

            // NOVI ATRIBUTI
            String kontaktTelefon
                    = rs.getString("dermatolog.kontaktTelefon");

            String email
                    = rs.getString("dermatolog.email");

            return new Dermatolog(
                    id,
                    ime,
                    prezime,
                    korisnickoIme,
                    lozinka,
                    kontaktTelefon,
                    email
            );
        }

        return null;
    }

    @Override
    public String getValueForUpdate() {

        return "ime='" + ime
                + "', prezime='" + prezime
                + "', korisnickoIme='" + korisnickoIme
                + "', lozinka='" + lozinka
                + "', kontaktTelefon='" + kontaktTelefon
                + "', email='" + email + "'";
    }

    @Override
    public String getWhere() {

        if (condition != null) {

            return " WHERE dermatolog.ime LIKE '%"
                    + condition
                    + "%' OR dermatolog.prezime LIKE '%"
                    + condition
                    + "%' OR dermatolog.korisnickoIme LIKE '%"
                    + condition + "%'";
        }

        return "";
    }

    @Override
    public Object[] getObjectArray() {

        Object[] niz = {
            ime,
            prezime,
            korisnickoIme,
            kontaktTelefon,
            email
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
            "Ime",
            "Prezime",
            "Korisničko ime",
            "Kontakt telefon",
            "Email"
        };

        return kolone;
    }

    @Override
    public String getWhereRb() {
        return condition;
    }
}
