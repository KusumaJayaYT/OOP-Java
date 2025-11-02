package pertemuan05;

import pertemuan03.mahasiswa;

public class modifier {

    public String nama1;
    protected String nama2;
    private String nama3;

    public void data2() {
        System.out.println("Data2 " + nama2);
    }

    protected void data3() {
        System.out.println("Data3 " + nama3);
        pertemuan03.mahasiswa mhs = 
                new mahasiswa("","","","","");
        mhs.lihatBiodata();
    }

}
