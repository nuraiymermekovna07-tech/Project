import java.time.LocalDate;

public class ClothingProduct extends Product {
    private String size;
    private String season;

    public ClothingProduct(String name, double price, int quantity,
                           String size, String season) {
        super(name, price, quantity);
        this.size = size;
        this.season = season;
        // TODO: вызвать конструктор родителя
        // TODO: инициализировать свои поля
    }

    public static void displayAllProducts(Product[] warehouse) {

    }

    // Одежда не портится — реализация уже дана, объяснить почему именно так
    @Override
    public boolean isExpired() {
        return false;
    }

    // РЕАЛИЗОВАТЬ: сезонная распродажа — скидка 30% на одежду не в сезон
    @Override
    public double getDiscountedPrice() {

        String currentSeason = getCurrentSeason();

            if (season.equals("Зима") && currentSeason.equals("Лето")) {
                return getPrice() * 0.7;
            }

            if (season.equals("Лето") && currentSeason.equals("Зима")) {
                return getPrice() * 0.7;
            }

            return getPrice();
        }


        // TODO: получить текущий сезон через getCurrentSeason()

        // TODO: если season == "Зима" и текущий == "Лето", скидка 30%
        // TODO: если season == "Лето" и текущий == "Зима", скидка 30%
        // TODO: иначе обычная цена



    @Override
    public boolean isExpired(LocalDate expirationDate) {
        return false;
    }

    // РЕАЛИЗОВАТЬ: условия хранения одежды
    @Override
    public String getStorageConditions() {
        // TODO: вернуть подходящую строку условий хранения одежды
        return "Хранить в месте где нет прямых солнечных лучей!";
    }

    // РЕАЛИЗОВАТЬ: вывести инфо + размер и сезон
    @Override
    public void displayInfo() {
        System.out.println(name + " " + price + " " + quantity + " " + size + " " + season);
        // TODO: вывести название, цену со скидкой, количество
        // TODO: вывести размер и сезон
    }

    @Override
    public double originalPrice() {
        return price;
    }

    private String getCurrentSeason() {
        return "Зима"; // упрощение для задания
    }
}