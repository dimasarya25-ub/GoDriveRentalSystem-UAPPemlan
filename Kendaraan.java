public abstract class Kendaraan{
    String kodeKendaraan, namaKendaraan;
    double hargaSewaPerHari;
    boolean isTersedia;

    public Kendaraan(String kode, String nama, double harga) {
        this.kodeKendaraan = kode;
        this.namaKendaraan = nama;
        this.hargaSewaPerHari = harga;
        this.isTersedia = true;
    }
    public String getKodeKendaraan() {
        return kodeKendaraan;
    }
    public void setKodeKendaraan(String kodeKendaraan) {
        this.kodeKendaraan = kodeKendaraan;
    }
    public String getNamaKendaraan() {
        return namaKendaraan;
    }
    public void setNamaKendaraan(String namaKendaraan) {
        this.namaKendaraan = namaKendaraan;
    }
    public double getHargaSewaPerHari() {
        return hargaSewaPerHari;
    }
    public void setHargaSewaPerHari(double hargaSewaPerHari) {
        this.hargaSewaPerHari = hargaSewaPerHari;
    }
    public boolean isTersedia(){
        return isTersedia;
    }
    public void setTersedia(boolean isTersedia) {
        this.isTersedia = isTersedia;
    }
    public abstract void tampilInfo();
    public abstract double hitungBiayaDasar(int lamaSewa);
}