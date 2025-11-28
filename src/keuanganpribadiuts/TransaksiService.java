package keuanganpribadiuts;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Implementasi dari TransaksiRepository.
 * Menyimpan data transaksi dan menyediakan fungsi perhitungan.
 */
public class TransaksiService implements TransaksiRepository {

    private final List<Transaksi> data = new ArrayList<>();

    @Override
    public List<Transaksi> findAll() {
        return Collections.unmodifiableList(data);
    }

    @Override
    public void add(Transaksi transaksi) {
        data.add(transaksi);
    }

    @Override
    public void update(int index, Transaksi transaksi) {
        if (index >= 0 && index < data.size()) {
            data.set(index, transaksi);
        }
    }

    @Override
    public void delete(int index) {
        if (index >= 0 && index < data.size()) {
            data.remove(index);
        }
    }

    @Override
    public void replaceAll(List<Transaksi> baru) {
        data.clear();
        if (baru != null) {
            data.addAll(baru);
        }
    }

    public double getTotalPemasukan() {
        double total = 0;
        for (Transaksi t : data) {
            if (t.getJenis() == Transaksi.JenisTransaksi.PEMASUKAN) {
                total += t.getJumlah();
            }
        }
        return total;
    }

    public double getTotalPengeluaran() {
        double total = 0;
        for (Transaksi t : data) {
            if (t.getJenis() == Transaksi.JenisTransaksi.PENGELUARAN) {
                total += t.getJumlah();
            }
        }
        return total;
    }

    public double getSaldo() {
        return getTotalPemasukan() - getTotalPengeluaran();
    }
}
