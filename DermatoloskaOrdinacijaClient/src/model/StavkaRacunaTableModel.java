/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;

public class StavkaRacunaTableModel extends AbstractTableModel {

    private List<StavkaRacuna> stavke = new ArrayList<>();

    private final String[] kolone = {
        "Redni broj",
        "Usluga",
        "Količina",
        "Cijena",
        "Iznos"
    };

    @Override
    public int getRowCount() {
        return stavke.size();
    }

    @Override
    public int getColumnCount() {
        return kolone.length;
    }

    @Override
    public String getColumnName(int column) {
        return kolone[column];
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        StavkaRacuna stavka = stavke.get(rowIndex);

        switch (columnIndex) {
            case 0:
                return stavka.getRedniBroj();
            case 1:
                return stavka.pretraziUslugu().getNaziv();
            case 2:
                return stavka.getKolicina();
            case 3:
                return stavka.getCijena();
            case 4:
                return stavka.getIznos();
            default:
                return null;
        }
    }

    public void dodajStavku(StavkaRacuna stavka) {
        stavke.add(stavka);
        fireTableDataChanged();
    }

    public void obrisiStavku(int red) {

        stavke.remove(red);

        fireTableDataChanged();
    }

    public double izracunajUkupanIznos() {
        double ukupno = 0;

        for (StavkaRacuna stavka : stavke) {
            ukupno += stavka.getIznos();
        }

        return ukupno;
    }

    public List<StavkaRacuna> getStavke() {
        return stavke;
    }

    public void setStavke(List<StavkaRacuna> stavke) {
        this.stavke = stavke;
        fireTableDataChanged();
    }

    public int sledeciRedniBroj() {

        int max = 0;

        for (StavkaRacuna stavka : stavke) {

            if (stavka.getRedniBroj() > max) {
                max = stavka.getRedniBroj();
            }
        }

        return max + 1;
    }

}
