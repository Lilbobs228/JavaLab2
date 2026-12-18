package model;
import billing.LoaderService;
public abstract class Van {
    private static final String SIZE_SMALL = "Малый фургон";
    private static final String SIZE_MEDIUM = "Средний фургон";
    private static final String SIZE_LARGE = "Большая фура";
    private static final String DEFAULT_SIZE = SIZE_SMALL;
    private static final String DEFAULT_MODEL = "Неизвестная модель";

    private static final double SMALL_PRICE_MULTIPLIER = 1.0;
    private static final double MEDIUM_PRICE_MULTIPLIER = 1.35;
    private static final double LARGE_PRICE_MULTIPLIER = 1.8;
    private static final double MIN_BASE_PRICE = 100.0;
    private static final int DEFAULT_LOADER_HOURS = 1;

    private final String model;
    private double basePrice;
    private String size;
    private LoaderService appliedLoaderService = null;

    protected Van(String model, double basePrice, String size) {
        if (model == null || model.isBlank()) {
            System.out.println("[WARNING] Модель не указана. Установлено значение: "
                    + DEFAULT_MODEL);
            this.model = DEFAULT_MODEL;
        } else {
            this.model = model;
        }
        setBasePrice(basePrice);
        setSize(size);
    }

    protected Van(String model, double basePrice) {
        this(model, basePrice, DEFAULT_SIZE);
    }

    public abstract double calculateBillingPrice();

    public double calculateBillingPrice(LoaderService loaderService) {
        return calculateBillingPrice(loaderService, DEFAULT_LOADER_HOURS);
    }

    public double calculateBillingPrice(LoaderService loaderService, int hours) {
        if (loaderService == null) {
            System.out.println("[WARNING] Услуга грузчика не указана и не добавлена к заказу.");
            return calculateBillingPrice();
        }
        if (hours <= 0) {
            System.out.println("[WARNING] Некорректное количество часов. Установлено: 1.");
            hours = DEFAULT_LOADER_HOURS;
        }

        appliedLoaderService = loaderService;
        return calculateBillingPrice() + loaderService.getHourlyRate() * hours;
    }

    protected final double calculateBaseRentalPrice() {
        return basePrice * getPriceMultiplier(size);
    }

    private static double getPriceMultiplier(String size) {
        return switch (size) {
            case SIZE_SMALL -> SMALL_PRICE_MULTIPLIER;
            case SIZE_MEDIUM -> MEDIUM_PRICE_MULTIPLIER;
            case SIZE_LARGE -> LARGE_PRICE_MULTIPLIER;
            default -> {
                System.out.println("[WARNING] Администратору: неизвестный тип фургона '"
                        + size + "'. Применен множитель 1.0.");
                yield SMALL_PRICE_MULTIPLIER;
            }
        };
    }

    public String getModel() {
        return model;
    }

    public double getBasePrice() {
        return basePrice;
    }

    public void setBasePrice(double basePrice) {
        if (!Double.isFinite(basePrice) || basePrice <= 0) {
            System.out.println("[WARNING] Базовая цена должна быть больше нуля. Установлено: "
                    + MIN_BASE_PRICE);
            this.basePrice = MIN_BASE_PRICE;
        } else {
            this.basePrice = basePrice;
        }
    }

    public String getSize() {
        return size;
    }

    public void setSize(String size) {
        if (size == null || !(size.equals(SIZE_SMALL)
                || size.equals(SIZE_MEDIUM) || size.equals(SIZE_LARGE))) {
            System.out.println("[WARNING] Неизвестный тип фургона: " + size
                    + ". Установлен тип: " + DEFAULT_SIZE);
            this.size = DEFAULT_SIZE;
        } else {
            this.size = size;
        }
    }

    public LoaderService getAppliedLoaderService() {
        return appliedLoaderService;
    }
}
