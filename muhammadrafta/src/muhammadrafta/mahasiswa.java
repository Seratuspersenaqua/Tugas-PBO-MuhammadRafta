package muhammadrafta;

public class mahasiswa {
    public String npm;
    public String nama;
    public double ipk; // Kembalikan IPK
    public int semester; // Kembalikan Semester

    public mahasiswa(String npm, String nama, double ipk, int semester) {
        this.npm = npm;
        this.nama = nama;
        this.ipk = ipk;
        this.semester = semester;
    }

    public void infoMahasiswa() {
        System.out.println("NPM      : " + npm);
        System.out.println("Nama     : " + nama);
        System.out.println("IPK      : " + ipk);
        System.out.println("Semester : " + semester);
    }
}