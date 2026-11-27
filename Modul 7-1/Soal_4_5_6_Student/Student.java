package Soal_4_5_6_Student;

public class Student {
    private String nama;
    private int kredit;
    private double gpa;
    private double poinMutu;

    public Student(String nama, int kredit, double poinMutu) {
        this.nama = nama;
        this.kredit = kredit;
        this.poinMutu = poinMutu;
        this.gpa = hitungGPA();
    }

    // Method a: Mengembalikan rata-rata indeks prestasi (poin mutu dibagi kredit)
    public double hitungGPA() {
        if (kredit == 0) return 0.0;
        return poinMutu / kredit;
    }

    // Method b: Menerima input kredit & poin mutu baru lalu memperbarui kredit, poin mutu, dan IP
    public void tambahKreditDanPoin(int kreditBaru, double poinMutuBaru) {
        this.kredit += kreditBaru;
        this.poinMutu += poinMutuBaru;
        this.gpa = hitungGPA();
    }

    public void tampilkanInfo() {
        System.out.printf("Nama: %s | Kredit: %d | Poin Mutu: %.1f | IP (GPA): %.2f%n",
                nama, kredit, poinMutu, gpa);
    }
}
