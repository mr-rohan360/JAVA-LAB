package ExperimentsJava;

public class Exp2 {
    static class Address {
        String city;
        Address(String city) { this.city = city; }
    }

    static class Student {
        int roll;
        Address address;
        Student(int roll, Address address) {
            this.roll = roll;
            this.address = address;
        }
    }

    static void move(Student s, String city) {
        s.address.city = city;            // changes the shared heap object
        s = new Student(99, s.address);   // reassigns the local copy only
        System.out.println("inside move : roll=" + s.roll);
    }

    public static void main(String[] args) {
        int count = 2;
        Address a = new Address("Hyderabad");
        Student s1 = new Student(1, a);
        Student s2 = new Student(2, a);

        move(s1, "Warangal");

        System.out.println("s1: roll=" + s1.roll + " city=" + s1.address.city);
        System.out.println("s2: roll=" + s2.roll + " city=" + s2.address.city);
        System.out.println("count=" + count);
    }
}
