import java.util.Locale;

public class VanLogistics {
    private static int totalOrdersCount = 0;
    private static double totalRevenue = 0.0;

    public static int getTotalOrdersCount() {
        return totalOrdersCount;
    }

    public static double getTotalRevenue() {
        return totalRevenue;
    }

    public static void registerPayment(double amount) {
        if (!Double.isFinite(amount) || amount < 0) {
            throw new IllegalArgumentException(
                    "Сумма оплаты должна быть конечным неотрицательным числом");
        }
        totalOrdersCount++;
        totalRevenue += amount;
    }

    public static void printGlobalStats() {
        System.out.println("\n===== ГЛОБАЛЬНАЯ СТАТИСТИКА VAN LOGISTICS =====");
        System.out.printf("Оплачено заказов: %d%n", totalOrdersCount);
        System.out.printf(Locale.ROOT, "Общая выручка: %.2f руб.%n", totalRevenue);
    }

    public static void main(String[] args) {
        LoaderService loader = new LoaderService("Услуги грузчика", 750.0);

        Van smallVan = new Van("ГАЗель Next", 3000.0);
        Van mediumVan = new Van("Mercedes-Benz Sprinter", 3000.0, "Средний фургон");
        Van largeVan = new Van("Volvo FH", 5000.0, "Большая фура");

        System.out.println("===== РАСЧЕТ ЗАКАЗОВ =====");

        double firstPrice = smallVan.calculateFinalPrice();
        printOrder(smallVan, firstPrice, "без услуг грузчика");
        registerPayment(firstPrice);

        double secondPrice = mediumVan.calculateFinalPrice(loader);
        printOrder(mediumVan, secondPrice, "грузчик на 1 час");
        registerPayment(secondPrice);

        double thirdPrice = largeVan.calculateFinalPrice(loader, 3);
        printOrder(largeVan, thirdPrice, "грузчик на 3 часа");
        registerPayment(thirdPrice);

        printGlobalStats();
    }

    private static void printOrder(Van van, double price, String details) {
        System.out.printf(Locale.ROOT,
                "%s | тип: %s | %s | к оплате: %.2f руб.%n",
                van.getModel(), van.getSize(), details, price);
    }
}
