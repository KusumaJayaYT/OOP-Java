package pertemuan02;

import java.util.Scanner;

public class latihan_soal_pert2 {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan Nilai Tugas:");
        float tugas = input.nextFloat();
        System.out.print("Masukkan Nilai Kuis:");
        float kuis = input.nextFloat();
        System.out.print("Masukkan Nilai UTS:");
        float uts = input.nextFloat();
        System.out.print("Masukkan Nilai UAS:");
        float uas = input.nextFloat();

        double pTugas, pKuis, pUts, pUas;

        pTugas = 0.20;
        pKuis = 0.20;
        pUts = 0.30;
        pUas = 0.30;

        double nilaiAkhir = ((tugas * pTugas) + (kuis * pKuis) + (uts * pUts) + (uas * pUas));
        String nilaiHuruf = " ";
        String predikat = " ";
        
        if (nilaiAkhir > 85 && nilaiAkhir <= 100) {
            nilaiHuruf = "A";
            predikat = "Sangat Baik";
        } else if (nilaiAkhir > 80 && nilaiAkhir <= 85) {
            nilaiHuruf = "AB";
            predikat = "Cukup Baik";
        } else if (nilaiAkhir > 75 && nilaiAkhir <= 80) {
            nilaiHuruf = "B";
            predikat = "Baik";
        } else if (nilaiAkhir > 70 && nilaiAkhir <= 75) {
            nilaiHuruf = "C";
            predikat = "Cukup";
        } else if (nilaiAkhir > 40 && nilaiAkhir <= 70) {
            nilaiHuruf = "D";
            predikat = "Kurang";
        } else if (nilaiAkhir == 0) {
            nilaiHuruf = "Tidak Lulus";
            predikat = "Gagal";
        } else{
            nilaiHuruf = "Nilai Tidak Valid";
            predikat = "Nilai Tidak Valid";
        }
        
        System.out.println("==========================");
        System.out.println("Nilai Akhir : " + nilaiAkhir + "(" + nilaiHuruf + ")");
        System.out.println("Predikat    : " + predikat);
        System.out.println("==========================");
    }
}
