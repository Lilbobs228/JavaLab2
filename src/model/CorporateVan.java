package model;
import billing.LoaderService;

public class CorporateVan extends Van {
    private static final int MIN_LICENSES_COUNT = 1;

    private final int activeLicensesCount;

    public CorporateVan(String model, double basePrice, String size,
            int activeLicensesCount) {
        super(model, basePrice, size);
        if (activeLicensesCount < MIN_LICENSES_COUNT) {
            System.out.println("[WARNING] Количество лицензий не может быть меньше 1. "
                    + "Установлено: 1.");
            this.activeLicensesCount = MIN_LICENSES_COUNT;
        } else {
            this.activeLicensesCount = activeLicensesCount;
        }
    }

    public int getActiveLicensesCount() {
        return activeLicensesCount;
    }

    @Override
    public double calculateBillingPrice() {
        return calculateBaseRentalPrice() * activeLicensesCount;
    }

    @Override
    public double calculateBillingPrice(LoaderService loaderService, int hours) {
        System.out.println("[WARNING] Для корпоративной аренды услуга грузчика не применяется. "
                + "Рассчитана стандартная цена.");
        return calculateBillingPrice();
    }
}
