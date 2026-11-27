package model;

import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;

public class DermatologTableModel extends AbstractTableModel {

    private List<Dermatolog> listaDermatologa;

    private final String[] kolone = {
        "ID",
        "Ime",
        "Prezime",
        "Korisničko ime",
        "Kontakt telefon",
        "Email"
    };

    public DermatologTableModel() {
        listaDermatologa = new ArrayList<>();
    }

    @Override
    public int getRowCount() {
        return listaDermatologa.size();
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

        Dermatolog dermatolog
                = listaDermatologa.get(rowIndex);

        switch (columnIndex) {

            case 0:
                return dermatolog.getIdDermatolog();

            case 1:
                return dermatolog.getIme();

            case 2:
                return dermatolog.getPrezime();

            case 3:
                return dermatolog.getKorisnickoIme();

            case 4:
                return dermatolog.getKontaktTelefon();

            case 5:
                return dermatolog.getEmail();

            default:
                return null;
        }
    }

    public Dermatolog getDermatologAt(int red) {
        return listaDermatologa.get(red);
    }

    public void setListaDermatologa(
            List<Dermatolog> listaDermatologa) {

        this.listaDermatologa = listaDermatologa;
        fireTableDataChanged();
    }
}
