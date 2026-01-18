package OOP;

public class TestRectangle {

    public static void main(String[] args) {

        Rectangle r1 = new Rectangle();
        r1.setlenght(15);
        r1.setWidth(20);
        r1.displyinfo();

        Car car1 = new Car();
        car1.getMake();
        car1.getModel();
        car1.displyinfo();

        Car car2 = new Car("ahmed", 22);
        car2.getMake();
        car2.getModel();
        car2.displyinfo();
    }
}
