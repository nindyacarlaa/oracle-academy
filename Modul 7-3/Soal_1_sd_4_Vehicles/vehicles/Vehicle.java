package vehicles;

public class Vehicle {
    // Soal 1.b.iii & iv: Static variables
    public static String MAKE = "Augur";
    public static int numVehicles = 0;

    // Soal 1.b.vi & vii: Instance variables
    private String chassisNo;
    private String model;

    // Soal 1.b.viii - xii: Constructor
    public Vehicle(String model) {
        numVehicles++;
        this.chassisNo = "ch" + numVehicles;
        this.model = model;
        System.out.println("Vehicle manufactured");
    }

    // Soal 1.b.xiii: Getter dan Setter untuk instance variables
    public String getChassisNo() {
        return chassisNo;
    }

    public void setChassisNo(String chassisNo) {
        this.chassisNo = chassisNo;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    // Soal 2.a: Method setMake untuk mengubah static variable MAKE
    public void setMake(String make) {
        Vehicle.MAKE = make;
    }

    // Soal 3 & 4: Nested static class Engine extends Vehicle
    public static class Engine extends Vehicle {
        private static final String MAKE = "Predicter";
        private static final int CAPACITY = 1600;

        // Soal 4.b & 4.c: Constructor meneruskan parameter model ke super constructor
        public Engine(String model) {
            super(model);
        }

        public static String getMAKE() {
            return MAKE;
        }

        public static int getCapacity() {
            return CAPACITY;
        }
    }

    // Soal 1.k & 3.g: Method toString() menampilkan detail vehicle & mesin
    @Override
    public String toString() {
        return "The vehicle is manufactured by: " + MAKE +
               "\nThe model type is " + this.model +
               "\nThe chassis number is " + this.chassisNo +
               "\nThe engine make is " + Engine.getMAKE() +
               "\nThe engine capacity is " + Engine.getCapacity() + "cc";
    }
}
