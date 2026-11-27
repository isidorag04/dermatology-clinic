package model;

import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;

public class DermatologSpecijalizacijaTableModel
        extends AbstractTableModel {

    private List<DermatologSpecijalizacija> lista;

    private final String[] kolone = {
        "Specijalizacija",
        "Nivo",
        "Datum sticanja"
    };

    public DermatologSpecijalizacijaTableModel() {
        lista = new ArrayList<>();
    }

    @Override
    public int getRowCount() {
        return lista.size();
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

        DermatologSpecijalizacija ds
                = lista.get(rowIndex);

        switch (columnIndex) {
            case 0:
                return ds.getSpecijalizacija().getNaziv();

            case 1:
                return ds.getSpecijalizacija().getNivo();

            case 2:
                return ds.getDatumSticanja();

            default:
                return null;
        }
    }

    public void dodaj(DermatologSpecijalizacija ds) {
        lista.add(ds);
        fireTableDataChanged();
    }

    public List<DermatologSpecijalizacija> getLista() {
        return lista;
    }

    public DermatologSpecijalizacija getStavka(int red) {
        return lista.get(red);
    }

    public void obrisi(int red) {
        lista.remove(red);
        fireTableDataChanged();
    }
}
