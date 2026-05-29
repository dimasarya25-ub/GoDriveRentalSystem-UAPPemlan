import java.util.ArrayList;

public class GoDriveRentalSystem {
    private ArrayList<Kendaraan> daftarKendaraan;

    public GoDriveRentalSystem() {
        daftarKendaraan = new ArrayList<>();
    }

    public void tambahKendaraan(Kendaraan k) {
        daftarKendaraan.add(k);
        System.out.println("[INFO] Kendaraan berhasil ditambahkan: "
                + k.getNamaKendaraan() + " (" + k.getKodeKendaraan() + ")");
    }

    public void tampilkanDaftarKendaraan() {
        System.out.println("\n=== DAFTAR ARMADA GODRIVE ===");
        if (daftarKendaraan.isEmpty()) {
            System.out.println("Belum ada kendaraan terdaftar.");
        } else {
            for (int i = 0; i < daftarKendaraan.size(); i++) {
                System.out.print((i + 1) + ". ");
                daftarKendaraan.get(i).tampilInfo();
            }
        }
        System.out.println();
    }

    public void sewaKendaraan(String kode, int lamaSewa, boolean isVIP)
            throws KendaraanTidakTersediaException {
        Kendaraan target = cariKendaraan(kode);

        if (target == null || !target.isTersedia()) {
            throw new KendaraanTidakTersediaException(
                "Kendaraan dengan kode " + kode + " gagal disewa. " +
                "Alasan: Kendaraan sedang disewa atau tidak ditemukan!");
        }

        target.setTersedia(false);
        double biayaDasar = target.hitungBiayaDasar(lamaSewa);

        System.out.println("\n=== TRANSAKSI SEWA GODRIVE ===");
        System.out.println("Kendaraan Berhasil Disewa!");
        System.out.printf("Unit          : %s (%s)%n",
                target.getNamaKendaraan(), target.getKodeKendaraan());
        System.out.printf("Lama Sewa     : %d hari%n", lamaSewa);

        double biayaHarian = target.getHargaSewaPerHari() * lamaSewa;
        System.out.printf("Biaya Dasar Harian : Rp %,.0f%n", biayaHarian);

        double totalBiaya = biayaDasar;

        if (target instanceof Mobil) {
            Mobil m = (Mobil) target;
            if (m.getJumlahKursi() > 5) {
                System.out.printf("Tambahan Kursi (>5): Rp 50,000%n");
            }
        } else if (target instanceof Motor) {
            Motor mo = (Motor) target;
            if (mo.getJenisTransmisi().equalsIgnoreCase("Matik")) {
                double biayaAsuransi = 10000 * lamaSewa;
                System.out.printf("Asuransi Transmisi Matik: Rp %,.0f%n", biayaAsuransi);
            }
        }

        // Diskon sewa lebih dari 7 hari (10%)
        if (lamaSewa > 7) {
            double diskonLama = totalBiaya * 0.10;
            System.out.printf("Diskon Sewa >7 Hari (10%%): -Rp %,.0f%n", diskonLama);
            totalBiaya -= diskonLama;
        }

        // Diskon Member VIP (10%)
        if (isVIP) {
            double diskonVIP = totalBiaya * 0.10;
            System.out.printf("Diskon Member VIP (10%%): -Rp %,.0f%n", diskonVIP);
            totalBiaya -= diskonVIP;
        }

        System.out.println("----------------------------------------");
        System.out.printf("TOTAL BIAYA AKHIR: Rp %,.0f%n%n", totalBiaya);
    }

    public void kembalikanKendaraan(String kode) {
        Kendaraan target = cariKendaraan(kode);
        if (target == null) {
            System.out.println("[ERROR] Kendaraan dengan kode " + kode + " tidak ditemukan.");
            return;
        }
        if (target.isTersedia()) {
            System.out.println("[ERROR] Kendaraan " + target.getNamaKendaraan()
                    + " (" + kode + ") belum disewa.");
            return;
        }
        target.setTersedia(true);
        System.out.println("[INFO] Kendaraan " + target.getNamaKendaraan()
                + " (" + kode + ") berhasil dikembalikan. Status: Tersedia.");
    }

    private Kendaraan cariKendaraan(String kode) {
        for (Kendaraan k : daftarKendaraan) {
            if (k.getKodeKendaraan().equalsIgnoreCase(kode)) {
                return k;
            }
        }
        return null;
    }
}