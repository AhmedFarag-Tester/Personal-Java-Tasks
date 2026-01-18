package OOP;

public class Person {

    String name;
    String address;
    int age;

    public void sleep() {
        System.out.println(name + "is sleeping");
    }

    public void eat() {
        System.out.println(name + "is eating");
    }

    public void walk() {
        System.out.println(name + "is walking");

    }

    public void displyinfo() {
        System.out.println("name: " + name);
        System.out.println("age: " + age);
        System.out.println("address: " + address);

    }
}