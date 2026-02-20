import java.time.LocalDate;
import java.util.UUID;

public abstract class Product {
    protected String name;
    protected double price;
    protected int quantity;
    private String productId;

    public Product(String name, double price, int quantity) {
        this.name = name;
        this.price = price;
        this.quantity = quantity;
        this.productId = UUID.randomUUID().toString();
        // TODO: инициализировать поля
        // productId генерируется автоматически
    }
    public String getProductId() {
        return productId;
    }public void setProductId(String productId) {
        this.productId = productId;
    }public void setQuantity(int quantity) {
        this.quantity = quantity;
    }public void setPrice(double price) {
        this.price = price;
    }


    // Одежда не портится — реализация уже дана, объяснить почему именно так
    public abstract boolean isExpired();

    // АБСТРАКТНЫЕ МЕТОДЫ — тела нет, наследник ОБЯЗАН реализовать
    // Иначе — ошибка компиляции!
    public abstract double getDiscountedPrice();


    // РЕАЛИЗОВАТЬ: проверка срока годности
    public abstract boolean isExpired(LocalDate expirationDate);

    public abstract String getStorageConditions();
    public abstract void displayInfo();

    // КОНКРЕТНЫЙ метод — общий для всех, переопределять не нужно
    // Формула: getDiscountedPrice() * quantity
    public double getTotalValue() {

        // TODO: реализовать
        return price * quantity;
    }

    public String getName()  { return name; }
    public double getPrice() { return price; }
    public int getQuantity() { return quantity; }

    public abstract double originalPrice();

    public class WarehouseManagerr {

        // Рассчитывает общую стоимость всех товаров с учетом скидок
        // ПОЛИМОРФИЗМ: автоматически вызовет правильный getDiscountedPrice()
        // у каждого наследника свой!
        public static double calculateTotalValue(Product[] products) {
            // TODO: пройти по массиву
            for(Product product : products) {
                System.out.println(product.getTotalValue());
            }
            // TODO: для каждого товара вызвать getTotalValue()
            // TODO: суммировать и вернуть результат
            return products.length + products[0].getTotalValue();
        }

        // Находит все просроченные товары
        // ПОЛИМОРФИЗМ: вызовет isExpired() для каждого товара
        // у FoodProduct — проверяет дату, у остальных — всегда false
        public static Product[] findExpiredProducts(Product[] products) {
            // TODO: первый проход — посчитать количество просроченных
            int counter = 0;
            for(Product product : products) {
                if(product.isExpired()) {
                    counter++;
                }Product product1 = product;
                for(Product p : products) {
                    if(p.isExpired()) {
                        product1 = p;
                        System.out.println(product1.isExpired());
                    }
                }
            }
            // TODO: создать массив нужного размера
            // TODO: второй проход — заполнить массив просроченными товарами
            return null;
        }

        // Выводит информацию обо всех товарах
        // ПОЛИМОРФИЗМ: каждый тип выведет свою информацию через displayInfo()
        public static void displayAllProducts(Product[] products) {
            for(Product product : products) {
                System.out.println(product.getTotalValue());
                System.out.println(product + " ------- ");
            }
            // TODO: пройти по массиву
            // TODO: для каждого товара вызвать displayInfo()
            // TODO: вывести разделитель "---" между товарами
        }
        public static void originalPrice(Product[] products) {
            for(Product product : products) {
                System.out.println(product.getPrice() * product.getQuantity());
           }}
           // public static void getDiscountedPrice(Product[] products) {
           // for(Product product : products) {
            //
        //   System.out.println(product.getTotalValue());
           public static double getDiscountedPrice(Product[] products) {
               double sum = 0;
               for (Product p : products) {
                   sum += p.getPrice() * p.getQuantity();
               }
               return sum;
            }
            }
}