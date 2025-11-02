package pertemuan05;

public class menuUtama {
    public static void main(String[] args) {
        modifier m = new modifier();
        m.nama1 = "Kusjay";
        m.nama2 = "Anjay";
        m.data2();
        m.data3();
        
        Dosen dsn1 = new Dosen();
        dsn1.NIDN = "98723";
        dsn1.Nama = "Ketut Budiarta";
        dsn1.Alamat = "Denpasar";
        dsn1.Email = "ketutbudi@gmail.com";
        dsn1.Jabatan = "PBO";
        dsn1.lihatBiodata();
        dsn1.inputNilai();
    }
}
