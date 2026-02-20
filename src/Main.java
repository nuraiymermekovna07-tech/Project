import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {

        // 1. Создайте массив для хранения товаров
        Product[] warehouse = new Product[18];


        // ПОДСКАЗКА: new Product() — вызовет ошибку компиляции, почему?
        // Product является абстрактным классом — нельзя создать напрямую!

        // 2. Заполните массив разными типами товаров:
        warehouse[0] = new ElectronicsProduct("Phone",123.3,2,12,"Apple");
        warehouse[1] = new ClothingProduct("Suit",200.3,3,"s","Chanel");
        warehouse[2] = new FoodProduct("Apple",23.0,24, LocalDate.EPOCH,true);

        // 5 ElectronicsProduct (разные бренды, гарантии, количества)
        warehouse[3] = new ElectronicsProduct("Phone",100.9,8,1,"Samsung");
        warehouse[4] = new ElectronicsProduct("Printer",1900.0,2,9,"Canon");
        warehouse[5] = new ElectronicsProduct("Laptop",234.0,2,19,"Lenovo");
        warehouse[6] = new ElectronicsProduct("Computer",345.0,1,2,"Apple");
        warehouse[7] = new ElectronicsProduct("Phone",567,9,4,"Google");
        // TODO: warehouse[0] = new ElectronicsProduct(...)
        // TODO: warehouse[1] = new ElectronicsProduct(...)
        // TODO: warehouse[2] = new ElectronicsProduct(...)
        // TODO: warehouse[3] = new ElectronicsProduct(...)
        // TODO: warehouse[4] = new ElectronicsProduct(...)

        // 5 FoodProduct (разные сроки годности, хотя бы 2 просроченных)
        warehouse[8] = new FoodProduct("Milk", 50, 10,
                LocalDate.now().minusDays(3), false);

        warehouse[9] = new FoodProduct("Cheese", 150, 5,
                LocalDate.now().plusDays(10), true);

        warehouse[10] = new FoodProduct("Yogurt", 40, 15,
                LocalDate.now().minusDays(1), false);

        warehouse[ 11] = new FoodProduct("Bread", 30, 5,
                LocalDate.now().plusDays(2), true);

        warehouse[12] = new FoodProduct("Juice", 70, 12,
                LocalDate.now().plusDays(9), true);

        // TODO: warehouse[5] = new FoodProduct(...)
        // TODO: warehouse[6] = new FoodProduct(...)
        // TODO: warehouse[7] = new FoodProduct(...)
        // TODO: warehouse[8] = new FoodProduct(...)
        // TODO: warehouse[9] = new FoodProduct(...)

        // 5 ClothingProduct (разные размеры и сезоны)
        warehouse[13] = new ClothingProduct("Jacket", 250, 10, "M", "Winter");
        warehouse[14] = new ClothingProduct("T-Shirt", 40, 5, "L", "Summer");
        warehouse[15] = new ClothingProduct("Sweater", 120, 15, "S", "Autumn");
        warehouse[16] = new ClothingProduct("Shorts", 60, 7, "M", "Summer");
        warehouse[17] = new ClothingProduct("Coat", 300, 20, "XL", "Winter");

        // TODO: warehouse[10] = new ClothingProduct(...)
        // TODO: warehouse[11] = new ClothingProduct(...)
        // TODO: warehouse[12] = new ClothingProduct(...)
        // TODO: warehouse[13] = new ClothingProduct(...)
        // TODO: warehouse[14] = new ClothingProduct(...)

        // 3. Выведите информацию обо ВСЕХ товарах
        // ПОЛИМОРФИЗМ: один метод — разный вывод для каждого типа!
        ElectronicsProduct.displayAllProducts(warehouse);
        ClothingProduct.displayAllProducts(warehouse);
        FoodProduct.displayAllProducts(warehouse);

        // TODO: вызвать WarehouseManager.displayAllProducts(warehouse)

        // 4. Посчитайте и выведите общую стоимость склада с учетом скидок
        // TODO: вызвать WarehouseManager.calculateTotalValue(warehouse)
        // TODO: вывести результат
        double total = WarehouseManager.calculateTotalValue(warehouse);
        System.out.println("Общая стоимость склада: " + total);

        // 5. Найдите и выведите все просроченные товары
        // TODO: вызвать WarehouseManager.findExpiredProducts(warehouse)
        // TODO: пройти по результату и вывести название каждого товара
        Product[] expired = WarehouseManager.findExpiredProducts(warehouse);

        System.out.println("Просроченные товары:");

        if (expired.length == 0) {
            System.out.println("Нет просроченных товаров");
        } else {
            for (Product product : expired) {
                if (product != null) {
                    System.out.println(product.getName());
                }
            }
        }


        // 6. Посчитайте и выведите общую экономию от всех скидок
        // TODO: вызвать WarehouseManager.calculateTotalDiscount(warehouse)
        // TODO: вывести результат
        double totalDiscount = WarehouseManager.calculateTotalDiscount(warehouse);
        System.out.println("Общая экономия от всех скидок: " + totalDiscount);


        // 7. Выведите условия хранения для всех товаров
        // TODO: вызвать WarehouseManager.printStorageRequirements(warehouse)
        WarehouseManager.printStorageRequirements(warehouse);


        // 8. Найдите и выведите самый дорогой товар
        // TODO: вызвать WarehouseManager.findMostExpensive(warehouse)
        // TODO: вызвать displayInfo() у найденного товара
        Product mostExpensive = WarehouseManager.findMostExpensive(warehouse);
        System.out.println("Самый дорогой товар:");
        mostExpensive.displayInfo(); // полиморфный метод вывода информации


        // 9. Найдите товары определённого типа через instanceof
        // TODO: вызвать WarehouseManager.findByType(warehouse, ElectronicsProduct.class)
        // TODO: вызвать WarehouseManager.findByType(warehouse, FoodProduct.class)
        // TODO: вызвать WarehouseManager.findByType(warehouse, ClothingProduct.class)
        // TODO: вывести количество найденных товаров каждого типа
        Product[] electronics = WarehouseManager.findByType(warehouse, ElectronicsProduct.class);
        Product[] foods = WarehouseManager.findByType(warehouse, FoodProduct.class);
        Product[] clothes = WarehouseManager.findByType(warehouse, ClothingProduct.class);

        System.out.println("Электроника: " + electronics.length + " шт.");
        System.out.println("Продукты питания: " + foods.length + " шт.");
        System.out.println("Одежда: " + clothes.length + " шт.");

        // 10. Посчитайте и выведите среднюю скидку по складу
        // TODO: вызвать WarehouseManager.calculateAverageDiscount(warehouse)
        // TODO: вывести результат в процентах
        double avgDiscount = WarehouseManager.calculateAverageDiscount(warehouse);
        System.out.println("Средняя скидка по складу: " + avgDiscount + "%");

    }
}