
import java.util.Locale;

import billing.LoaderService;
import model.CorporateVan;
import model.UserVan;
import model.Van;
import service.NotificationService;
import service.impl.EmailNotification;
import service.impl.SmsNotification;

public class Main {
    private static int totalSubscribersCount = 0;
    private static double totalRevenue = 0.0;

    private final NotificationService notificationService;

    public Main(NotificationService notificationService) {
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
        if (notificationService instanceof SmsNotification && !isValidPhoneNumber(contact)) {
            System.out.println("[WARNING] Оплата отклонена: некорректный номер телефона " + contact);
            return;
        }
        if (notificationService instanceof EmailNotification && !isValidEmail(contact)) {
            System.out.println("[WARNING] Оплата отклонена: некорректный Email " + contact);
            return;
        }

        totalSubscribersCount++;
        totalRevenue += finalPrice;

        String message = String.format(Locale.ROOT,
                "Оплата аренды %s принята. Сумма: %.2f руб.",
                sub.getModel(), finalPrice);
        notificationService.sendNotification(message, contact);
    }

    private static boolean isValidPhoneNumber(String phoneNumber) {
        return phoneNumber != null && phoneNumber.matches("(?:\\+7|8)\\d{10}");
    }

    private static boolean isValidEmail(String email) {
        return email != null
                && email.matches("[A-Za-z0-9!#$%&'*+/=?^_`{|}~-]+"
                        + "(?:\\.[A-Za-z0-9!#$%&'*+/=?^_`{|}~-]+)*@"
                        + "(?:[A-Za-z0-9](?:[A-Za-z0-9-]{0,61}[A-Za-z0-9])?\\.)+"
                        + "[A-Za-z]{2,63}");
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

        Main smsBilling = new Main(new SmsNotification());
        Van userVan = new UserVan("Mercedes-Benz Sprinter", 3000.0, "Средний фургон");
        double userPrice = userVan.calculateBillingPrice();

        System.out.println("===== ОПЛАТА ФИЗИЧЕСКИМ ЛИЦОМ =====");
        printPrice(userVan, userPrice);
        smsBilling.processPayment(userVan, "+79991234567", userPrice);

        Main emailBilling = new Main(new EmailNotification());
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
