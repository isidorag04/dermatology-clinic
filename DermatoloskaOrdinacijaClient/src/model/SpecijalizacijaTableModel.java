package model;

import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;

public class SpecijalizacijaTableModel extends AbstractTableModel {

    private List<Specijalizacija> specijalizacije;

    private final String[] kolone = {
        "ID",
        "Naziv",
        "Nivo"
    };

    public SpecijalizacijaTableModel() {
        specijalizacije = new ArrayList<>();
    }

    @Override
    public int getRowCount() {
        return specijalizacije.size();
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

        Specijalizacija s = specijalizacije.get(rowIndex);

        switch (columnIndex) {
            case 0:
                return s.getIdSpecijalizacija();

            case 1:
                return s.getNaziv();

            case 2:
                return s.getNivo();

            default:
                return null;
        }
    }

    public void setSpecijalizacije(
            List<Specijalizacija> specijalizacije) {

        this.specijalizacije = specijalizacije;
        fireTableDataChanged();
    }

    public Specijalizacija getSpecijalizacija(int red) {
        return specijalizacije.get(red);
    }
}
