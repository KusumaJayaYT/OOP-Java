package pertemuan03;

public class mahasiswa {
    //Constructor -> perintah yg dijalankan ketika object pertama kali dibuat
    //membuat constructor
    public mahasiswa(String nim, String nama, String alamat, String email, String prodi) {
        this.nim = nim;
        this.nama = nama;
        this.alamat = alamat;
        this.email = email;
        this.prodi = prodi;
    }
    //atribut -> data dari mahasiswa
    //          membuat atribut sama dengan variabel
    //nim, nama, alamat, email, prodi
    String nim;
    String nama;
    String alamat;
    String email;
    String prodi;

    //method -> tingkah laku dari mahasiswa
    //lihatBiodata, lihatKRS
    public void lihatBiodata() {
        System.out.println("NIM\t: " + nim);
        System.out.println("Nama\t: " + nama);
        System.out.println("Alamat\t: " + alamat);
        System.out.println("Email\t: " + email);
        System.out.println("Prodi\t: " + prodi);
    }

    void lihatKRS() {
        System.out.println("Ambil KRS");
    }


}
