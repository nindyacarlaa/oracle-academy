package Soal_5_TokoMusik;

public class MusicStoreDriver {
    public static void main(String[] args) {
        Guitar gitar1 = new Guitar(2000000, 5, true, 6, true);

        System.out.println("Jenis Gitar      : " + (gitar1.getIsElectric() ? "Elektrik" : "Akustik"));
        System.out.println("Jumlah Senar     : " + gitar1.getNumStrings());
        System.out.println("Stok Tersedia    : " + gitar1.getNumInStock());
        System.out.println("Status Diskon    : " + (gitar1.getOnSale() ? "On Sale (15% off)" : "Harga Normal"));
        System.out.printf("Harga Jual       : Rp %.0f%n", gitar1.getPrice());
        System.out.printf("Harga Karyawan   : Rp %.0f%n", gitar1.applyEmployeeDiscount());
    }
}
