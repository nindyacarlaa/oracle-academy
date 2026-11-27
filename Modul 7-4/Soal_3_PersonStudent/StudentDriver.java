package Soal_3_PersonStudent;

import java.util.Date;

public class StudentDriver {
    public static void main(String[] args) {
        Student mhs = new Student("Budi", "Santoso", "Wijaya", new Date(),
                "2026001", "Ilmu Komputer", "Sarjana", 2030);

        String[] nilaiSemester1 = {"A", "A-", "B+", "B", "A"};
        double ip = mhs.hitungIP(nilaiSemester1);

        System.out.println("Nama Mahasiswa : " + mhs.getName());
        System.out.println("NIM            : " + mhs.getNim());
        System.out.println("Jurusan Awal   : " + mhs.getJurusan());
        System.out.println("Gelar          : " + mhs.getGelar());
        System.out.println("Tahun Lulus    : " + mhs.getTahunKelulusan());
        System.out.printf("IP (GPA)       : %.2f%n", ip);

        mhs.ubahJurusan("Matematika");
        System.out.println("Jurusan Baru   : " + mhs.getJurusan());
    }
}
