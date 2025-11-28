package keuanganpribadiuts;

import javax.swing.table.AbstractTableModel;
import java.util.List;

/**
 * TableModel untuk JTable yang menampilkan data transaksi.
 * Menerapkan konsep Inheritance (extends AbstractTableModel).
 */
public class TransaksiTableModel extends AbstractTableModel {

    private final String[] kolom = {
            "Tanggal", "Deskripsi", "Jenis", "Jumlah"
    };

    private final TransaksiRepository repository;

    public TransaksiTableModel(TransaksiRepository repository) {
        this.repository = repository;
    }

    @Override
    public int getRowCount() {
        return repository.findAll().size();
    }

    @Override
    public int getColumnCount() {
        return kolom.length;
    }

    @Override
    public String getColumnName(int column) {
        return kolom[column];
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        List<Transaksi> data = repository.findAll();
        Transaksi t = data.get(rowIndex);

        switch (columnIndex) {
            case 0:
                return t.getTanggal();
            case 1:
                return t.getDeskripsi();
            case 2:
                return t.getJenis().name();
            case 3:
                return t.getJumlah();
            default:
                return null;
        }
    }

    public Transaksi getTransaksiAt(int rowIndex) {
        return repository.findAll().get(rowIndex);
    }

    public void reload() {
        fireTableDataChanged();
    }
}
