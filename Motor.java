public class Motor extends Kendaraan{
    String jenisTransmisi;
    int biayaAsuransi = 10000;

    public Motor(String kode, String nama, double harga, String jenisTransmisi) {
        super(kode, nama, harga);
        this.jenisTransmisi = jenisTransmisi;
    }
    
     public String getJenisTransmisi() {
        return jenisTransmisi;
    }

    public void setJenisTransmisi(String jenisTransmisi) {
        this.jenisTransmisi = jenisTransmisi;
    }

    public void tampilInfo(){
        System.out.printf("[MOTOR] Kode: %-6s | Nama: %-20s | JenisTransmisi: %s | Tarif: Rp%,.0f/hari | Status: %s%n", getKodeKendaraan(), getNamaKendaraan(), getJenisTransmisi(), getHargaSewaPerHari(),
        isTersedia() ? "Tersedia " : "Tidak Tersedia");
    }

    public double hitungBiayaDasar(int lamaSewa){
        double biaya = lamaSewa * getHargaSewaPerHari();
        if(jenisTransmisi.equalsIgnoreCase("Matik")){
            biaya += biayaAsuransi * lamaSewa;
        }
        return biaya;
    }
}