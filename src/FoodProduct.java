import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class FoodProduct extends Product {
    private LocalDate expirationDate;
    private boolean requiresRefrigeration;
    // true = нужен холодильник (молоко, мясо)
    // false = не нужен (хлеб, крупы)

    public FoodProduct(String name, double price, int quantity,
                       LocalDate expirationDate, boolean requiresRefrigeration) {
        super(name, price, quantity);
        this.expirationDate = expirationDate;
        this.requiresRefrigeration = requiresRefrigeration;
        // TODO: вызвать конструктор родителя
        // TODO: инициализировать свои поля
    }

    public static void displayAllProducts(Product[] warehouse) {
    }

    @Override
    public boolean isExpired() {
        return  expirationDate.isBefore(LocalDate.now());
    }

    // РЕАЛИЗОВАТЬ: скидка 50% если срок годности истекает скоро
    @Override
    public double getDiscountedPrice() {
        if (isExpiringSoon() == true) {
            return price * 0.5;
        }
        // TODO: если isExpiringSoon() == true, вернуть price * 0.5
        // иначе обычную цену
        else {
            return price;
        }
    }



    // РЕАЛИЗОВАТЬ: проверка срока годности
    @Override
    public boolean isExpired(LocalDate expirationDate) {
        return this.expirationDate.isBefore(LocalDate.now());

        }
        // TODO: сравнить expirationDate с текущей датой
        // если expirationDate < LocalDate.now() вернуть true



    // РЕАЛИЗОВАТЬ: условия хранения зависят от requiresRefrigeration
    @Override
    public String getStorageConditions() {
        if(requiresRefrigeration == true){
            return "Хранить в холодильнике при 0-4°С ";
        }
        // TODO: если requiresRefrigeration == true
        //       вернуть "Хранить в холодильнике при 0-4°C"
        //       иначе "Хранить в сухом прохладном месте"
        else{
            return "Хранить в сухом прохладном месте";
        }
    }

    // РЕАЛИЗОВАТЬ: вывести инфо + предупреждение если просрочено
    @Override
    public void displayInfo() {
        System.out.println(name + " " + getDiscountedPrice() + " " + quantity );
        System.out.println(expirationDate + " " + requiresRefrigeration);
        // TODO: вывести название, цену со скидкой, количество
        // TODO: вывести срок годности и требования к холодильнику
        if(isExpiringSoon() == true){
        }
        System.out.println("Просрочено");
        // TODO: если isExpired() == true, вывести "⚠ ПРОСРОЧЕНО!"
    }

    @Override
    public double originalPrice() {
return  price;
    }

    // Вспомогательный метод — реализовать самостоятельно
    private boolean isExpiringSoon() {
        if( ChronoUnit.DAYS.between(expirationDate, LocalDate.now()) < 7 ){
        }
        // TODO: вернуть true если до expirationDate осталось меньше 7 дней
        // Подсказка: используйте ChronoUnit.DAYS.between(LocalDate.now(), expirationDate)
        return true;
    }
}