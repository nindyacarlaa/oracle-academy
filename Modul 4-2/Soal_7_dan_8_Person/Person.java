package Soal_7_dan_8_Person;

// Standar latihan Oracle Academy 4-2 Nomor 7 & 8 (Object Class Person)
public class Person {
    private String name;
    private int age;

    // Constructor
    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    // Getter untuk name
    public String getName() {
        return name;
    }

    // Getter untuk age
    public int getAge() {
        return age;
    }

    // Setter untuk age
    public void setAge(int age) {
        this.age = age;
    }
}
