package model;

import java.text.SimpleDateFormat;
import java.util.List;
import javax.swing.table.AbstractTableModel;

public class PacijentTableModel extends AbstractTableModel {

    private final List<Pacijent> pacijenti;

    private final String[] kolone = {
        "ID",
        "Ime",
        "Prezime",
        "Telefon",
        "JMBG",
        "LBO",
        "Datum rođenja",
        "Subvencija",
        "Tip pacijenta"
    };

    public PacijentTableModel(List<Pacijent> pacijenti) {
        this.pacijenti = pacijenti;
    }

    @Override
    public int getRowCount() {
        return pacijenti.size();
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

        Pacijent pacijent = pacijenti.get(rowIndex);

        switch (columnIndex) {

            case 0:
                return pacijent.getIdPacijent();

            case 1:
                return pacijent.getIme();

            case 2:
                return pacijent.getPrezime();

            case 3:
                return pacijent.getBrojTelefona();

            case 4:
                return pacijent.getJmbg();

            case 5:
                return pacijent.getLbo();

            case 6:
                if (pacijent.getDatumRodjenja() == null) {
                    return "";
                }

                SimpleDateFormat sdf
                        = new SimpleDateFormat("dd.MM.yyyy");

                return sdf.format(
                        pacijent.getDatumRodjenja()
                );

            case 7:
                return pacijent.getSubvencija();

            case 8:
                return pacijent.getTipPacijenta();

            default:
                return null;
        }
    }

    public Pacijent getPacijentAt(int rowIndex) {
        return pacijenti.get(rowIndex);
    }
}
