package Soal_4_dan_5_Student;

public class ManagingPeople {
    public static void main(String[] args) {
        Student stu = new Student("Lisa", "Palombo", 123456789, "Active");

        System.out.println("Student Name: " + stu.fName + " " + stu.lName);
        System.out.println("Student ID: " + stu.stuId);
        System.out.println("Student Status: " + stu.stuStatus);
    }
}
