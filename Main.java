import java.util.List;
import java.util.Scanner;

public class Main {
    // Константы для меню
    private static final int SHOW_PRODUCTS = 1;
    private static final int FILTER_PRODUCTS = 2;
    private static final int ADD_TO_CART = 3;
    private static final int VIEW_CART = 4;
    private static final int CHECKOUT = 5;
    private static final int EXIT = 6;

    public static void main(String[] args) {
        Store store = new Store();
        store.initializeProducts(); // Инициализация товаров

        Cart cart = new Cart();

        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.println("1. Показать продукцию\n2. Фильтр продуктов\n3. Добавить в корзину\n4. Просмотр корзины\n5. Проверка\n6. Выход");
            int choice = scanner.nextInt();
            scanner.nextLine(); // consume the newline

            switch (choice) {
                case SHOW_PRODUCTS:
                    store.displayProducts();
                    break;
                case FILTER_PRODUCTS:
                    System.out.print("Введите ключевое слово: ");
                    String keyword = scanner.nextLine();
                    List<Product> filteredProducts = store.filterProducts(keyword);
                    filteredProducts.forEach(System.out::println);
                    break;
                case ADD_TO_CART:
                    System.out.print("Введите название товара для добавления в корзину: ");
                    String productName = scanner.nextLine();
                    for (Product product : store.products) {
                        if (product.getName().equals(productName.toLowerCase())) {
                            cart.addProduct(product);
                            System.out.println(productName + " добавлено в корзину.");
                        }
                    }
                    break;
                case VIEW_CART:
                    System.out.println("Ваша корзина: " + cart);
                    break;
                case CHECKOUT:
                    System.out.println("Оформление заказа: " + cart.calculateTotal() + " руб. ");
                    System.out.println("Оформление заказа завершено.");
                    cart = new Cart(); // сброс корзины после оформления заказа
                    break;
                case EXIT:
                    System.out.println("Ждём вас снова!");
                    return;
                default:
                    System.out.println("Неверный выбор! Пробовать снова.");
            }
        }
    }
}