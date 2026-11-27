/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;
import model.Racun;

public class RacunTableModel extends AbstractTableModel {

    private List<Racun> racuni;

    private final String[] kolone = {
        "ID računa",
        "Datum",
        "Pacijent",
        "Dermatolog",
        "Ukupan iznos"
    };

    public RacunTableModel() {
        racuni = new ArrayList<>();
    }

    public RacunTableModel(List<Racun> racuni) {
        this.racuni = racuni;
    }

    @Override
    public int getRowCount() {
        return racuni.size();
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

        Racun racun = racuni.get(rowIndex);

        switch (columnIndex) {
            case 0:
                return racun.getIdRacun();

            case 1:
                return racun.getDatum();

            case 2:
                return racun.pretraziPacijenta();

            case 3:
                return racun.pretraziDermatologa();

            case 4:
                return racun.getUkupanIznos();

            default:
                return null;
        }
    }

    public void setRacuni(List<Racun> racuni) {
        this.racuni = racuni;
        fireTableDataChanged();
    }

    public List<Racun> getRacuni() {
        return racuni;
    }

    public Racun getRacun(int red) {
        return racuni.get(red);
    }
}
