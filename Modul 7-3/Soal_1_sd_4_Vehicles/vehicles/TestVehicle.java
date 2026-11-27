package vehicles;

public class TestVehicle {
    public static void main(String[] args) {
        // Soal 1.c.iii & iv: Menampilkan nilai static sebelum objek dibuat
        System.out.println("Manufacturer: " + Vehicle.MAKE);
        System.out.println("Number of vehicles manufactured: " + Vehicle.numVehicles);

        // Soal 1.f - 1.l: Membuat vehicle1 dan vehicle2
        Vehicle vehicle1 = new Vehicle("Vision");
        System.out.println(vehicle1.toString());

        Vehicle vehicle2 = new Vehicle("Edict");
        System.out.println(vehicle2.toString());

        // Soal 2.a & 2.b: Mengubah static variable MAKE melalui vehicle2
        System.out.println("\n--- Setelah vehicle2.setMake(\"Seer\") ---");
        vehicle2.setMake("Seer");
        System.out.println(vehicle1.toString());
        System.out.println(vehicle2.toString());

        // Soal 4.d & 4.e: Membuat objek nested static class Engine (vehicle3)
        System.out.println("\n--- Uji Nested Static Class Engine ---");
        Vehicle.Engine vehicle3 = new Vehicle.Engine("Fortune");
        System.out.println("Vehicle number " + vehicle3.getChassisNo() +
                " is a " + vehicle3.getModel() +
                " model and has an engine capacity of " +
                Vehicle.Engine.getCapacity() + "cc");

        // Soal 1.m: Menampilkan total jumlah mobil yang diproduksi
        System.out.println("\nNumber of vehicles manufactured: " + Vehicle.numVehicles);
    }
}
