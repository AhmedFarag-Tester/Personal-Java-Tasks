package OOP.Interfaces;

public class CD implements RetailItem, Displyable {

    double price;
    String title;
    String artist;


    public CD(double price, String title, String artist) {

        this.price = price;
        this.title = title;
        this.artist = artist;

    }

    public double getPrice() {
        return price;
    }

    public void disply() {
        System.out.println("Name: " + name + "\nPrice: " + price + "\n Title: " + title + "\n Artist: " + artist);
    }
}

