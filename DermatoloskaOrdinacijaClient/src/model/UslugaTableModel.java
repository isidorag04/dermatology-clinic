package model;

import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;

public class UslugaTableModel extends AbstractTableModel {

    private List<Usluga> listaUsluga;

    private final String[] kolone = {
        "ID",
        "Naziv",
        "Opis",
        "Cijena"
    };

    public UslugaTableModel() {
        listaUsluga = new ArrayList<>();
    }

    public UslugaTableModel(List<Usluga> listaUsluga) {
        this.listaUsluga = listaUsluga;
    }

    @Override
    public int getRowCount() {
        return listaUsluga.size();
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

        Usluga usluga = listaUsluga.get(rowIndex);

        switch (columnIndex) {
            case 0:
                return usluga.getIdUsluga();

            case 1:
                return usluga.getNaziv();

            case 2:
                return usluga.getOpis();

            case 3:
                return usluga.getCijena();

            default:
                return null;
        }
    }

    public Usluga getUslugaAt(int rowIndex) {
        return listaUsluga.get(rowIndex);
    }

    public List<Usluga> getListaUsluga() {
        return listaUsluga;
    }

    public void setListaUsluga(List<Usluga> listaUsluga) {
        this.listaUsluga = listaUsluga;
        fireTableDataChanged();
    }
}
