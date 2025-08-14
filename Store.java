import java.util.ArrayList;
import java.util.List;

public class Store {
    List<Product> products = new ArrayList<>();

    // Константы для цены товаров
    private static final double Telephone_PRICE = 5555.99;
    private static final double TV_PRICE = 5700.99;
    private static final double OVEN_PRICE = 33000.99;
    private static final double PC_PRICE = 99999.99;

    public void addProduct(Product product) {
        products.add(product);
    }

    public List<Product> filterProducts(String keyword) {
        List<Product> filtered = new ArrayList<>();
        for (Product product : products) {
            if (product.getName().contains(keyword.toLowerCase())) {
                filtered.add(product);
            }
        }
        return filtered;
    }

    public void displayProducts() {
        products.forEach(System.out::println);
    }

    // Метод для первоначального добавления товаров
    public void initializeProducts() {
        addProduct(new Product("Телефон", Telephone_PRICE, "Samsung"));
        addProduct(new Product("Телевизор",TV_PRICE, "Lg"));
        addProduct(new Product("Духовка",OVEN_PRICE,"Gorenie"));
        addProduct(new Product("ПК",PC_PRICE,"MSI"));
    }
}
