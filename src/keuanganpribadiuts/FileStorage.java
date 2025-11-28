package keuanganpribadiuts;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Utilitas untuk menyimpan dan memuat data transaksi ke/dari file teks.
 * Format CSV sederhana: tanggal;deskripsi;jenis;jumlah
 */
public class FileStorage {

    // MENYIMPAN DATA KE FILE (EKSPOR)
    public static void simpanKeFile(File file, List<Transaksi> data) throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(file))) {
            writer.write("tanggal;deskripsi;jenis;jumlah");
            writer.newLine();

            for (Transaksi t : data) {
                writer.write(
                        t.getTanggal() + ";" +
                        escape(t.getDeskripsi()) + ";" +
                        t.getJenis().name() + ";" +
                        t.getJumlah()
                );
                writer.newLine();
            }
        }
    }

    // MEMUAT DATA DARI FILE (IMPOR)
    public static List<Transaksi> muatDariFile(File file) throws IOException {
        List<Transaksi> hasil = new ArrayList<>();

        if (!file.exists()) {
            return hasil;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            boolean header = true;

            while ((line = reader.readLine()) != null) {
                if (header) {  // skip baris header
                    header = false;
                    continue;
                }

                if (line.trim().isEmpty()) continue; // skip baris kosong

                String[] parts = line.split(";", -1);
                if (parts.length < 4) continue;

                String tanggal = parts[0];
                String deskripsi = unescape(parts[1]);
                String jenisStr = parts[2];
                String jumlahStr = parts[3];

                Transaksi.JenisTransaksi jenis = Transaksi.JenisTransaksi.valueOf(jenisStr);
                double jumlah = Double.parseDouble(jumlahStr);

                hasil.add(new Transaksi(tanggal, deskripsi, jumlah, jenis));
            }
        }

        return hasil;
    }

    private static String escape(String text) {
        if (text == null) return "";
        return text.replace(";", ",");
    }

    private static String unescape(String text) {
        return text;
    }
}
