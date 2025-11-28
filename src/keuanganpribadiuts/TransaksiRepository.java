package keuanganpribadiuts;

import java.util.List;

/**
 * Interface untuk abstraksi data transaksi.
 * Kita menerapkan konsep Abstraction dan Polymorphism.
 */
public interface TransaksiRepository {

    List<Transaksi> findAll();

    void add(Transaksi transaksi);

    void update(int index, Transaksi transaksi);

    void delete(int index);

    void replaceAll(List<Transaksi> baru);
}
