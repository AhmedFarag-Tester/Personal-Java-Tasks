package OOP;

public class Rectangle {

    private double lenght;
    private double width;

    public void setlenght(double l) {
        lenght = l;
    }

    public double getLenght() {
        return lenght;
    }

    public double getWidth() {
        return width;
    }

    public void setWidth(double w) {
        width = w;
    }

    public double getarea() {
        return lenght * width;
    }

    public void displyinfo() {
        System.out.println(getarea());
    }

}
