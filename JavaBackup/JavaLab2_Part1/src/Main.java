public class Main {
    private static int passedChecks = 0;

    public static void main(String[] args) {
        testPriceCalculations();
        testSettersAndValidation();
        testPaymentStatistics();

        System.out.println("Все проверки пройдены: " + passedChecks);
    }

    private static void testPriceCalculations() {
        LoaderService loader = new LoaderService("Услуги грузчика", 750.0);
        Van van = new Van("Mercedes-Benz Sprinter", 3000.0, "Средний фургон");

        assertEquals(4050.0, van.calculateFinalPrice(), "Стоимость без грузчика");
        assertEquals(4800.0, van.calculateFinalPrice(loader), "Грузчик на один час");
        assertTrue(van.getAppliedLoaderService() == loader, "Услуга сохраняется в заказе");
        assertEquals(6300.0, van.calculateFinalPrice(loader, 3), "Грузчик на три часа");

        Van defaultVan = new Van("ГАЗель Next", 3000.0);
        assertEquals("Малый фургон", defaultVan.getSize(), "Тип по умолчанию");
        assertEquals(3000.0, defaultVan.calculateFinalPrice(), "Тариф малого фургона");
    }

    private static void testSettersAndValidation() {
        LoaderService loader = new LoaderService("Услуги грузчика", 750.0);
        loader.setHourlyRate(800.0);
        assertEquals(800.0, loader.getHourlyRate(), "Изменение ставки грузчика");

        Van van = new Van("Volvo FH", 5000.0, "Большая фура");
        van.setBasePrice(6000.0);
        assertEquals(10800.0, van.calculateFinalPrice(), "Изменение базовой стоимости");

        assertThrows(() -> new Van("", 1000.0), "Пустая модель отклоняется");
        assertThrows(() -> new LoaderService("Грузчик", -1.0), "Отрицательная ставка отклоняется");
        assertThrows(() -> van.setSize("Неизвестный тип"), "Неизвестный тип отклоняется");
        assertThrows(() -> van.calculateFinalPrice(loader, 0), "Нулевое число часов отклоняется");
    }

    private static void testPaymentStatistics() {
        int initialOrders = VanLogistics.getTotalOrdersCount();
        double initialRevenue = VanLogistics.getTotalRevenue();

        VanLogistics.registerPayment(1000.0);
        VanLogistics.registerPayment(500.0);

        assertEquals(initialOrders + 2, VanLogistics.getTotalOrdersCount(), "Количество заказов");
        assertEquals(initialRevenue + 1500.0, VanLogistics.getTotalRevenue(), "Общая выручка");
        assertThrows(() -> VanLogistics.registerPayment(-100.0), "Отрицательная оплата отклоняется");
    }

    private static void assertEquals(double expected, double actual, String message) {
        if (Math.abs(expected - actual) > 0.000001) {
            throw new AssertionError(message + ": ожидалось " + expected + ", получено " + actual);
        }
        passedChecks++;
    }

    private static void assertEquals(int expected, int actual, String message) {
        if (expected != actual) {
            throw new AssertionError(message + ": ожидалось " + expected + ", получено " + actual);
        }
        passedChecks++;
    }

    private static void assertEquals(String expected, String actual, String message) {
        if (!expected.equals(actual)) {
            throw new AssertionError(message + ": ожидалось " + expected + ", получено " + actual);
        }
        passedChecks++;
    }

    private static void assertTrue(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError(message);
        }
        passedChecks++;
    }

    private static void assertThrows(Runnable action, String message) {
        try {
            action.run();
        } catch (IllegalArgumentException exception) {
            passedChecks++;
            return;
        }
        throw new AssertionError(message + ": ожидалось IllegalArgumentException");
    }
}
