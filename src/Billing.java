import java.util.Locale;

public class Billing {
    private static int totalSubscribersCount = 0;
    private static double totalRevenue = 0.0;

    private final NotificationService notificationService;

    public Billing(NotificationService notificationService) {
        if (notificationService == null) {
            throw new IllegalArgumentException("Сервис уведомлений должен быть указан");
        }
        this.notificationService = notificationService;
    }

    public void processPayment(Van sub, String contact, double finalPrice) {
        if (sub == null) {
            System.out.println("[WARNING] Оплата отклонена: аренда не указана.");
            return;
        }
        if (!Double.isFinite(finalPrice) || finalPrice <= 0) {
            System.out.println("[WARNING] Оплата отклонена: некорректная сумма " + finalPrice);
            return;
        }

        totalSubscribersCount++;
        totalRevenue += finalPrice;

        String message = String.format(Locale.ROOT,
                "Оплата аренды %s принята. Сумма: %.2f руб.",
                sub.getModel(), finalPrice);
        notificationService.sendNotification(message, contact);
    }

    public static int getTotalSubscribersCount() {
        return totalSubscribersCount;
    }

    public static double getTotalRevenue() {
        return totalRevenue;
    }

    public static void printGlobalStats() {
        System.out.println("\n===== ГЛОБАЛЬНАЯ СТАТИСТИКА BILLING =====");
        System.out.printf("Оплачено заказов: %d%n", totalSubscribersCount);
        System.out.printf(Locale.ROOT, "Общая выручка: %.2f руб.%n", totalRevenue);
    }

    public static void main(String[] args) {
        LoaderService loader = new LoaderService("Услуги грузчика", 750.0);

        Billing smsBilling = new Billing(new SmsNotification());
        Van userVan = new UserVan("Mercedes-Benz Sprinter", 3000.0, "Средний фургон");
        double userPrice = userVan.calculateBillingPrice();

        System.out.println("===== ОПЛАТА ФИЗИЧЕСКИМ ЛИЦОМ =====");
        printPrice(userVan, userPrice);
        smsBilling.processPayment(userVan, "+79991234567", userPrice);

        Billing emailBilling = new Billing(new EmailNotification());
        Van corporateVan = new CorporateVan("Volvo FH", 5000.0, "Большая фура", 5);

        System.out.println("\n===== ОПЛАТА ЮРИДИЧЕСКИМ ЛИЦОМ =====");
        double corporatePrice = corporateVan.calculateBillingPrice(loader);
        printPrice(corporateVan, corporatePrice);
        emailBilling.processPayment(corporateVan, "fleet@company.ru", corporatePrice);

        printGlobalStats();
    }

    private static void printPrice(Van van, double price) {
        System.out.printf(Locale.ROOT, "%s | тип: %s | к оплате: %.2f руб.%n",
                van.getModel(), van.getSize(), price);
    }
}
