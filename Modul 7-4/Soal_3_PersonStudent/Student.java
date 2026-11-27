package Soal_3_PersonStudent;

import java.util.Date;

public class Student extends Person {
    private String nim;
    private double gpa;
    private String jurusan;
    private String gelar;
    private int tahunKelulusan;

    public Student(String firstName, String middleName, String lastName, Date dateOfBirth,
                   String nim, String jurusan, String gelar, int tahunKelulusan) {
        super(firstName, middleName, lastName, dateOfBirth);
        this.nim = nim;
        this.jurusan = jurusan;
        this.gelar = gelar;
        this.tahunKelulusan = tahunKelulusan;
        this.gpa = 0.0;
    }

    public String getNim() {
        return nim;
    }

    public double getGpa() {
        return gpa;
    }

    public String getJurusan() {
        return jurusan;
    }

    public String getGelar() {
        return gelar;
    }

    public int getTahunKelulusan() {
        return tahunKelulusan;
    }

    // Method untuk mengubah jurusan mahasiswa
    public void ubahJurusan(String jurusanBaru) {
        this.jurusan = jurusanBaru;
    }

    // Method untuk menghitung IP berdasarkan array nilai huruf
    public double hitungIP(String[] daftarNilai) {
        if (daftarNilai == null || daftarNilai.length == 0) {
            this.gpa = 0.0;
            return this.gpa;
        }

        double totalPoin = 0.0;
        for (String nilai : daftarNilai) {
            switch (nilai.toUpperCase()) {
                case "A":  totalPoin += 4.0; break;
                case "A-": totalPoin += 3.67; break;
                case "B+": totalPoin += 3.33; break;
                case "B":  totalPoin += 3.0; break;
                case "B-": totalPoin += 2.67; break;
                case "C+": totalPoin += 2.33; break;
                case "C":  totalPoin += 2.0; break;
                case "D":  totalPoin += 1.0; break;
                case "F":  totalPoin += 0.0; break;
                default:   totalPoin += 0.0; break;
            }
        }

        this.gpa = totalPoin / daftarNilai.length;
        return this.gpa;
    }
}
