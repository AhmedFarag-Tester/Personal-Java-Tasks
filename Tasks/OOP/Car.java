package OOP;

public class Car {

    private String make;
    private int model;

    public Car() {
        make = "toyota";
        model = 2010;
    }

    public Car(String m, int mo) {
        make = m;
        model = mo;
    }

    public void setmake(String m) {

        if (m == "Toyota" || m == "Honda" || m == "Mercedis") {
            make = m;
        } else
            System.out.println("invalid input");
    }

    public String getMake() {
        return make;
    }

    public int getModel() {
        return model;
    }

    public void setModel(int mo) {
        if (mo >= 2010) {
            model = mo;
        } else
            System.out.println("invalid unput");
    }

    public void displyinfo() {
        System.out.println("Maker is: " + make);
        System.out.println("Model is: " + model);

    }
}
