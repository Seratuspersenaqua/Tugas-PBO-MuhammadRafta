package muhammadrafta.akademis; // Pastikan package-nya benar

public class MataKuliah {
    public String kode_mk;
    public String nama_mk;

    public MataKuliah(String kode_mk, String nama_mk) {
        this.kode_mk = kode_mk;
        this.nama_mk = nama_mk;
    }

    public void infoMataKuliah() {
        System.out.println("Kode MK: " + kode_mk);
        System.out.println("Nama MK: " + nama_mk);
    }
}