package OOP;

public class People {

    String name;
    double age;
    String address;
    String nationality;

    public People() {

    }


    public People(String n, double a, String ad, String na) {
        name = n;
        age = a;
        address = ad;
        nationality = na;

    }

    public String getName() {
        return name;
    }

    public void setName(String n) {
        name = n;
    }

    public double getAge() {
        return age;
    }

    public void setAge(double a) {
        age = a;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String ad) {
        address = ad;
    }

    public String getNationality() {
        return nationality;
    }

    public void setNationality(String na) {
        nationality = na;
    }

    public void printAllData() {
        System.out.println("Name: " + name + "\n Age: " + age + "\n Nationality: " + nationality + "\n Address: " + address);
    }

}