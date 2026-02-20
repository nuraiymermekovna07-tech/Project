public class WarehouseManager {

    // Считает экономию от всех скидок для массива товаров
    public static double economy(Product[] products) {
        double sum = 0;
        for (Product product : products) {
            sum += product.originalPrice() - product.getDiscountedPrice();
        }
        return sum;
    }

    // Считает общую экономию от всех скидок
    public static double calculateTotalDiscount(Product[] products) {
        return economy(products);
    }

    // Выводит условия хранения для каждого товара
    // Используется полиморфизм: каждый наследник Product реализует getStorageConditions()
    public static void printStorageRequirements(Product[] products) {
        for (Product product : products) {
            System.out.println(product.getName() + ": " + product.getStorageConditions());
        }
    }

    // Находит самый дорогой товар по цене со скидкой
    public static Product findMostExpensive(Product[] products) {
        if (products == null || products.length == 0) {
            return null;
        }

        Product most = products[0];
        for (Product product : products) {
            if (product.getDiscountedPrice() > most.getDiscountedPrice()) {
                most = product;
            }
        }
        return most;
    }

    // Находит все товары определённого типа
    public static Product[] findByType(Product[] products, Class<?> type) {
        int count = 0;
        for (Product product : products) {
            if (type.isInstance(product)) {
                count++;
            }
        }

        Product[] result = new Product[count];
        int index = 0;
        for (Product product : products) {
            if (type.isInstance(product)) {
                result[index++] = product;
            }
        }

        return result;
    }

    // Считает среднюю скидку по складу в процентах
    public static double calculateAverageDiscount(Product[] products) {
        if (products == null || products.length == 0) {
            return 0;
        }

        double totalDiscountPercent = 0;
        for (Product product : products) {
            double price = product.getPrice();
            double discounted = product.getDiscountedPrice();
            if (price != 0) {
                double discount = (price - discounted) / price * 100;
                totalDiscountPercent += discount;
            }
        }

        return totalDiscountPercent / products.length;
    }

    // Считает общую стоимость товаров на складе (со скидкой)
    public static double calculateTotalValue(Product[] products) {
        double sum = 0;
        for (Product product : products) {
            sum = sum + product.getDiscountedPrice() * product.getQuantity();
        }
        return sum;
    }

    // Находит все просроченные товары
    public static Product[] findExpiredProducts(Product[] products) {
        int count = 0;
        for (Product product : products) {
            if (product.isExpired()) {
                count++;
            }
        }

        Product[] expired = new Product[count];
        int index = 0;
        for (Product product : products) {
            if (product.isExpired()) {
                expired[index++] = product;
            }
        }

        return expired;
    }
}