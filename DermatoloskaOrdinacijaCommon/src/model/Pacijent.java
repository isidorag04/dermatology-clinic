package model;

import java.io.Serializable;
import java.sql.Date;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Pacijent implements Serializable, Odo {

    private int idPacijent;
    private String ime;
    private String prezime;
    private String brojTelefona;
    private String jmbg;
    private String lbo;
    private Date datumRodjenja;
    private double subvencija;

    private TipPacijenta tipPacijenta;
    private String condition;

    public Pacijent() {
    }

    public Pacijent(int idPacijent, String ime, String prezime,
            String brojTelefona, TipPacijenta tipPacijenta) {

        this.idPacijent = idPacijent;
        this.ime = ime;
        this.prezime = prezime;
        this.brojTelefona = brojTelefona;
        this.tipPacijenta = tipPacijenta;
    }

    /*
     * STARI KONSTRUKTOR OSTAVLJAMO.
     */
    public Pacijent(String ime, String prezime,
            String brojTelefona, TipPacijenta tipPacijenta) {

        this.ime = ime;
        this.prezime = prezime;
        this.brojTelefona = brojTelefona;
        this.tipPacijenta = tipPacijenta;
    }

    /*
     * NOVI KONSTRUKTOR SA SVIM ATRIBUTIMA
     */
    public Pacijent(int idPacijent,
            String ime,
            String prezime,
            String brojTelefona,
            String jmbg,
            String lbo,
            Date datumRodjenja,
            double subvencija,
            TipPacijenta tipPacijenta) {

        this.idPacijent = idPacijent;
        this.ime = ime;
        this.prezime = prezime;
        this.brojTelefona = brojTelefona;
        this.jmbg = jmbg;
        this.lbo = lbo;
        this.datumRodjenja = datumRodjenja;
        this.subvencija = subvencija;
        this.tipPacijenta = tipPacijenta;
    }

    /*
     * NOVI KONSTRUKTOR ZA KREIRANJE PACIJENTA,
     * kada još nemamo idPacijent.
     */
    public Pacijent(String ime,
            String prezime,
            String brojTelefona,
            String jmbg,
            String lbo,
            Date datumRodjenja,
            double subvencija,
            TipPacijenta tipPacijenta) {

        this.ime = ime;
        this.prezime = prezime;
        this.brojTelefona = brojTelefona;
        this.jmbg = jmbg;
        this.lbo = lbo;
        this.datumRodjenja = datumRodjenja;
        this.subvencija = subvencija;
        this.tipPacijenta = tipPacijenta;
    }

    public int getIdPacijent() {
        return idPacijent;
    }

    public void setIdPacijent(int idPacijent) {
        this.idPacijent = idPacijent;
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

    public String getBrojTelefona() {
        return brojTelefona;
    }

    public void setBrojTelefona(String brojTelefona) {
        this.brojTelefona = brojTelefona;
    }

    // =========================
    // NOVI GETTERI I SETTERI
    // =========================

    public String getJmbg() {
        return jmbg;
    }

    public void setJmbg(String jmbg) {
        this.jmbg = jmbg;
    }

    public String getLbo() {
        return lbo;
    }

    public void setLbo(String lbo) {
        this.lbo = lbo;
    }

    public Date getDatumRodjenja() {
        return datumRodjenja;
    }

    public void setDatumRodjenja(Date datumRodjenja) {
        this.datumRodjenja = datumRodjenja;
    }

    public double getSubvencija() {
        return subvencija;
    }

    public void setSubvencija(double subvencija) {
        this.subvencija = subvencija;
    }

    public TipPacijenta getTipPacijenta() {
        return tipPacijenta;
    }

    public void setTipPacijenta(TipPacijenta tipPacijenta) {
        this.tipPacijenta = tipPacijenta;
    }

    public String getCondition() {
        return condition;
    }

    /*
     * PRETRAGA PO IMENU ILI PREZIMENU
     *
     * OVAJ DIO NISMO MIJENJALI.
     */
    public void setCondition(String condition) {

        if (this.condition != null) {

            this.condition
                    += " AND (pacijent.ime LIKE '%" + condition
                    + "%' OR pacijent.prezime LIKE '%" + condition + "%')";

        } else {

            this.condition
                    = " WHERE (pacijent.ime LIKE '%" + condition
                    + "%' OR pacijent.prezime LIKE '%" + condition + "%')";
        }
    }

    @Override
    public String toString() {
        return ime + " " + prezime;
    }

    @Override
    public int hashCode() {
        return Objects.hash(idPacijent);
    }

    @Override
    public boolean equals(Object obj) {

        if (this == obj) {
            return true;
        }

        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }

        Pacijent other = (Pacijent) obj;

        return idPacijent == other.idPacijent;
    }

    @Override
    public String getTableName() {
        return "pacijent";
    }

    /*
     * ČITANJE LISTE PACIJENATA IZ BAZE
     */
    @Override
    public List<Odo> getList(ResultSet rs) throws Exception {

        List<Odo> lista = new ArrayList<>();

        while (rs.next()) {

            int idPacijent
                    = rs.getInt("pacijent.idPacijent");

            String ime
                    = rs.getString("pacijent.ime");

            String prezime
                    = rs.getString("pacijent.prezime");

            String brojTelefona
                    = rs.getString("pacijent.brojTelefona");

            // NOVI ATRIBUTI

            String jmbg
                    = rs.getString("pacijent.jmbg");

            String lbo
                    = rs.getString("pacijent.lbo");

            Date datumRodjenja
                    = rs.getDate("pacijent.datumRodjenja");

            double subvencija
                    = rs.getDouble("pacijent.subvencija");

            TipPacijenta tip = new TipPacijenta();

            tip.setIdTipPacijenta(
                    rs.getInt("tip_pacijenta.idTipPacijenta")
            );

            tip.setNaziv(
                    rs.getString("tip_pacijenta.naziv")
            );

            Pacijent pacijent = new Pacijent(
                    idPacijent,
                    ime,
                    prezime,
                    brojTelefona,
                    jmbg,
                    lbo,
                    datumRodjenja,
                    subvencija,
                    tip
            );

            lista.add(pacijent);
        }

        return lista;
    }

    /*
     * KOLONE KOJE SE UPISUJU PRILIKOM INSERTA
     */
    @Override
    public String getColumnForInsert() {

        return "ime, prezime, brojTelefona, "
                + "tipPacijenta, jmbg, lbo, datumRodjenja, subvencija";
    }

    /*
     * VRIJEDNOSTI KOJE SE UPISUJU U BAZU
     */
    @Override
    public String getValueForInsert() {

        String datum;

        if (datumRodjenja == null) {
            datum = "NULL";
        } else {
            datum = "'" + datumRodjenja + "'";
        }

        String jmbgVrijednost;

        if (jmbg == null) {
            jmbgVrijednost = "NULL";
        } else {
            jmbgVrijednost = "'" + jmbg + "'";
        }

        String lboVrijednost;

        if (lbo == null) {
            lboVrijednost = "NULL";
        } else {
            lboVrijednost = "'" + lbo + "'";
        }

        return "'" + ime + "', '"
                + prezime + "', '"
                + brojTelefona + "', "
                + tipPacijenta.getIdTipPacijenta() + ", "
                + jmbgVrijednost + ", "
                + lboVrijednost + ", "
                + datum + ", "
                + subvencija;
    }

    @Override
    public String getGeneretedKey() {

        return "pacijent.idPacijent=" + idPacijent;
    }

    /*
     * ČITANJE JEDNOG PACIJENTA IZ BAZE
     */
    @Override
    public Odo getObject(ResultSet rs) throws Exception {

        if (rs.next()) {

            int idPacijent
                    = rs.getInt("pacijent.idPacijent");

            String ime
                    = rs.getString("pacijent.ime");

            String prezime
                    = rs.getString("pacijent.prezime");

            String brojTelefona
                    = rs.getString("pacijent.brojTelefona");

            // NOVI ATRIBUTI

            String jmbg
                    = rs.getString("pacijent.jmbg");

            String lbo
                    = rs.getString("pacijent.lbo");

            Date datumRodjenja
                    = rs.getDate("pacijent.datumRodjenja");

            double subvencija
                    = rs.getDouble("pacijent.subvencija");

            TipPacijenta tip = new TipPacijenta();

            tip.setIdTipPacijenta(
                    rs.getInt("tip_pacijenta.idTipPacijenta")
            );

            tip.setNaziv(
                    rs.getString("tip_pacijenta.naziv")
            );

            return new Pacijent(
                    idPacijent,
                    ime,
                    prezime,
                    brojTelefona,
                    jmbg,
                    lbo,
                    datumRodjenja,
                    subvencija,
                    tip
            );
        }

        return null;
    }

    /*
     * UPDATE PACIJENTA
     */
    @Override
    public String getValueForUpdate() {

        String datum;

        if (datumRodjenja == null) {
            datum = "NULL";
        } else {
            datum = "'" + datumRodjenja + "'";
        }

        String jmbgVrijednost;

        if (jmbg == null) {
            jmbgVrijednost = "NULL";
        } else {
            jmbgVrijednost = "'" + jmbg + "'";
        }

        String lboVrijednost;

        if (lbo == null) {
            lboVrijednost = "NULL";
        } else {
            lboVrijednost = "'" + lbo + "'";
        }

        return "ime='" + ime
                + "', prezime='" + prezime
                + "', brojTelefona='" + brojTelefona
                + "', tipPacijenta="
                + tipPacijenta.getIdTipPacijenta()
                + ", jmbg=" + jmbgVrijednost
                + ", lbo=" + lboVrijednost
                + ", datumRodjenja=" + datum
                + ", subvencija=" + subvencija;
    }

    @Override
    public String getWhere() {

        if (condition != null) {
            return condition;
        }

        return "";
    }

    /*
     * PODACI KOJI SE PRIKAZUJU U TABELI
     */
    @Override
    public Object[] getObjectArray() {

        Object[] niz = {
            ime,
            prezime,
            brojTelefona,
            jmbg,
            lbo,
            datumRodjenja,
            subvencija,
            tipPacijenta.getNaziv()
        };

        return niz;
    }

    /*
     * JOIN SA TIPOM PACIJENTA
     */
    @Override
    public String join() {

        return " JOIN tip_pacijenta ON "
                + "tip_pacijenta.idTipPacijenta="
                + "pacijent.tipPacijenta";
    }

    /*
     * NAZIVI KOLONA U TABELI NA FORMI
     */
    @Override
    public String[] getColumnName() {

        String[] kolone = {
            "Ime",
            "Prezime",
            "Broj telefona",
            "JMBG",
            "LBO",
            "Datum rođenja",
            "Subvencija",
            "Tip pacijenta"
        };

        return kolone;
    }

    @Override
    public String getWhereRb() {

        return "pacijent.idPacijent=" + idPacijent;
    }

    /*
     * PRETRAGA PO TIPU PACIJENTA
     *
     * OVO OSTAVLJAMO KAKO SMO VEĆ SREDILI.
     */
    public void setCondition(TipPacijenta tipPacijenta) {

        if (tipPacijenta == null) {
            return;
        }

        if (condition != null) {

            condition
                    += " AND pacijent.tipPacijenta="
                    + tipPacijenta.getIdTipPacijenta();

        } else {

            condition
                    = " WHERE pacijent.tipPacijenta="
                    + tipPacijenta.getIdTipPacijenta();
        }
    }
}