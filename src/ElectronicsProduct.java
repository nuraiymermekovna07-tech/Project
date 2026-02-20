import java.time.LocalDate;

public class ElectronicsProduct extends Product {
    private int warrantyMonths;
    private String brand;

    public ElectronicsProduct(String name, double price, int quantity,
                              int warrantyMonths, String brand) {
        super(name, price, quantity);
        this.warrantyMonths = warrantyMonths;
        this.brand = brand;
        // TODO: вызвать конструктор родителя
        // TODO: инициализировать свои поля
    }

    public static void displayAllProducts(Product[] warehouse) {
    }

    // Электроника не портится — реализация уже дана, объяснить почему именно так
   // @Override
   // public boolean isExpired() {
       // return false;


    @Override
    public boolean isExpired() {
        return false;
    }

    // РЕАЛИЗОВАТЬ: скидка 10% если quantity > 5
    @Override
    public double getDiscountedPrice() {
        if(quantity >5){
            return price * 0.9;
        }
        // TODO: если quantity > 5, вернуть price * 0.9
        // иначе вернуть обычную цену
        return price;
    }

    @Override
    public boolean isExpired(LocalDate expirationDate) {
        return false;
    }

    // РЕАЛИЗОВАТЬ: особые условия хранения
    @Override
    public String getStorageConditions() {
        // TODO: вернуть "Сухое помещение, температура 15-25°C"
        return "Сухое помещение,температура 15-25С";
    }

    // РЕАЛИЗОВАТЬ: вывести инфо о товаре + бренд и гарантия
    @Override
    public void displayInfo() {
        System.out.println(name + " " + getDiscountedPrice() + " " + quantity);
        // TODO: вывести название, цену со скидкой, количество
        System.out.println(brand + " " + warrantyMonths);
        // TODO: дополнительно вывести бренд и гарантию
    }

    @Override
    public double originalPrice() {
        return price;
    }

    public int getWarrantyMonths() { return warrantyMonths; }
}