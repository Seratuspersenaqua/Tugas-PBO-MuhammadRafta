package muhammadrafta;

import muhammadrafta.akademis.MataKuliah; 

public class Muhammadrafta {

    public static void main(String[] args) {
        
        // Memanggil Mahasiswa dengan 4 data (NPM, Nama, IPK, Semester)
        mahasiswa mhs = new mahasiswa("2410010409", "Muhammad Rafta", 3.75, 4);
        
        System.out.println("=== DATA MAHASISWA ===");
        mhs.infoMahasiswa();
        
        System.out.println(""); 

        // Memanggil MataKuliah dengan 2 data (Kode MK, Nama MK)
        MataKuliah mk = new MataKuliah("MK001", "Pemrograman Berorientasi Objek");
        
        System.out.println("=== DATA MATA KULIAH ===");
        mk.infoMataKuliah();
    }
}