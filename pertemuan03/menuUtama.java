package pertemuan03;

public class menuUtama {

    public static void main(String[] args) {
        mahasiswa mhs1 = new mahasiswa(
                "240040100",
                "Kusuma Jaya",
                "Denpasar Selatan",
                "kusumajaya@gmail.com",
                "Sistem Informasi"
        );
        mhs1.lihatBiodata();
        System.out.println("===============================");
        mhs1.nim = "240040100";
        mhs1.nama = "Kusjay";
        mhs1.alamat = "Denpasar";
        mhs1.email = "kusjay@gmail.com";
        mhs1.prodi = "Teknologi Informasi";
        mhs1.lihatBiodata();
        System.out.println("===============================");
        
        mahasiswa mhs2 = new mahasiswa(
                "240040180",
                "Asep Jarwo",
                "Gianyar",
                "asepjarwo@gmail.com",
                "Bisnis Digital"
        );
        mhs2.lihatBiodata();

        mhs1.lihatKRS();
    }
}
