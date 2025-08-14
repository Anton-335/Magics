

public class Product {
    private String name;
    private double price;
    private String manufacturer;

    public Product(String name, double price, String manufacturer) {
        this.name = name;
        this.price = price;
        this.manufacturer = manufacturer;
    }

    @Override
    public String toString() {
        return name + " - " + price +  " руб. " +" (" + manufacturer + ")";
    }

    public double getPrice() {
        return price;
    }

    public String getName() {
        return name.toLowerCase();
    }
}



