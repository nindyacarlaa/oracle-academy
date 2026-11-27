package Soal_1_sd_9_Fish;

public class Fish {
    // Soal 1: Instance variables
    String typeOfFish;
    int friendliness;

    // Soal 2: Public no-argument constructor
    public Fish() {
        typeOfFish = "Unknown";
        friendliness = 3;
    }

    // Soal 3: Public parameterized constructor
    public Fish(String t, int f) {
        typeOfFish = t;
        friendliness = f;
    }

    // Soal 5: Method getFriendliness()
    public int getFriendliness() {
        return friendliness;
    }

    // Soal 7: Method nicestFish menerima dua ikan
    public static Fish nicestFish(Fish f1, Fish f2) {
        if (f1.getFriendliness() >= f2.getFriendliness()) {
            return f1;
        } else {
            return f2;
        }
    }

    // Soal 8: Variable argument method nicestFish (varargs)
    public static Fish nicestFish(Fish... fishes) {
        if (fishes.length == 0) {
            return null;
        }
        Fish temp = fishes[0];
        for (int i = 1; i < fishes.length; i++) {
            if (fishes[i].getFriendliness() > temp.getFriendliness()) {
                temp = fishes[i];
            }
        }
        return temp;
    }
}
