package Soal_1_sd_9_Fish;

public class FishDriver {
    public static void main(String[] args) {
        // Soal 6: Inisialisasi 2 ikan baru (Amber dan James)
        Fish Amber = new Fish("AngelFish", 5);
        Fish James = new Fish("Guppy", 3);

        // Uji Soal 7 (2 parameter)
        Fish palingRamah2 = Fish.nicestFish(Amber, James);
        System.out.println("Hasil uji 2 ikan - Ikan paling ramah: " + palingRamah2.typeOfFish +
                " (Tingkat keramahan: " + palingRamah2.getFriendliness() + ")");

        // Uji Soal 8 & 9 (Variable argument method dengan Amber dan James)
        Fish palingRamahVarargs = Fish.nicestFish(Amber, James);
        System.out.println("Hasil uji varargs - Ikan yang dikembalikan: " +
                (palingRamahVarargs == Amber ? "Amber" : "James") +
                " (" + palingRamahVarargs.typeOfFish + ", keramahan: " +
                palingRamahVarargs.getFriendliness() + ")");
    }
}
