
public class ProsesAkhirBulan {

    public void potongBiayaAdmin(Rekening[] semua) {
        for (Rekening r : semua) {
            int biaya = r.potongBiayaAdmin();

            System.out.printf("%s biaya admin  : %s%n",
                    r.getNomor(),
                    Rekening.formatRupiah(biaya));
        }
    }

    public void tambahBunga(BerBunga[] berbunga) {
        for (BerBunga b : berbunga) {
            int bunga = b.tambahBunga();

            System.out.printf("%s bunga        : %s%n",
                    b.getNomor(),
                    Rekening.formatRupiah(bunga));
        }
    }

    // Autodebet hanya menerima rekening yang memiliki
    // kemampuan BisaDitarik, bukan semua jenis Rekening.
    public void autodebet(BisaDitarik[] bisaDitarik, int jumlah) {
        for (BisaDitarik r : bisaDitarik) {
            String hasil = r.tarik(jumlah)
                    ? Rekening.formatRupiah(jumlah)
                    : "gagal";

            System.out.printf("%s autodebet    : %s%n",
                    r.getNomor(), hasil);
        }
    }
}

