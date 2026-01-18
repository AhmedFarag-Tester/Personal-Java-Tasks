package OOP;

public class TestStudent {
    public static void main(String[] args) {

        Student std1 = new Student("Ahmed", 28, "cairo", "Egyption", 5, "it", 3.2);

        System.out.println(std1.getName());
        System.out.println(std1.getAge());
        System.out.println(std1.getAddress());
        System.out.println(std1.getNationality());
        System.out.println(std1.getStudyLevel());
        System.out.println(std1.getSpecialization());
        System.out.println(std1.getGpa());

    }
}
