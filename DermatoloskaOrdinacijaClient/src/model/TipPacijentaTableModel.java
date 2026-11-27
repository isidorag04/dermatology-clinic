/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;
import model.TipPacijenta;

public class TipPacijentaTableModel extends AbstractTableModel {

    private List<TipPacijenta> tipoviPacijenata;
    private final String[] kolone = {"ID", "Naziv"};

    public TipPacijentaTableModel() {
        tipoviPacijenata = new ArrayList<>();
    }

    @Override
    public int getRowCount() {
        return tipoviPacijenata.size();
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

        TipPacijenta tipPacijenta =
                tipoviPacijenata.get(rowIndex);

        switch (columnIndex) {
            case 0:
                return tipPacijenta.getIdTipPacijenta();
            case 1:
                return tipPacijenta.getNaziv();
            default:
                return null;
        }
    }

    public void setTipoviPacijenata(
            List<TipPacijenta> tipoviPacijenata) {

        this.tipoviPacijenata = tipoviPacijenata;
        fireTableDataChanged();
    }

    public TipPacijenta getTipPacijenta(int red) {
        return tipoviPacijenata.get(red);
    }
}
