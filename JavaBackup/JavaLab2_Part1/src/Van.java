public class Van {
    private static final String SIZE_SMALL = "Малый фургон";
    private static final String SIZE_MEDIUM = "Средний фургон";
    private static final String SIZE_LARGE = "Большая фура";
    private static final String DEFAULT_SIZE = SIZE_SMALL;

    private static final double SMALL_PRICE_MULTIPLIER = 1.0;
    private static final double MEDIUM_PRICE_MULTIPLIER = 1.35;
    private static final double LARGE_PRICE_MULTIPLIER = 1.8;
    private static final int DEFAULT_LOADER_HOURS = 1;

    private final String model;
    private double basePrice;
    private String size;
    private LoaderService appliedLoaderService = null;

    public Van(String model, double basePrice, String size) {
        if (model == null || model.isBlank()) {
            throw new IllegalArgumentException("Модель фургона не может быть пустой");
        }
        this.model = model;
        validateBasePrice(basePrice);
        this.basePrice = basePrice;
        getPriceMultiplier(size);
        this.size = size;
    }

    public Van(String model, double basePrice) {
        this(model, basePrice, DEFAULT_SIZE);
    }

    public double calculateFinalPrice() {
        return basePrice * getPriceMultiplier(size);
    }

    public double calculateFinalPrice(LoaderService loaderService) {
        return calculateFinalPrice(loaderService, DEFAULT_LOADER_HOURS);
    }

    public double calculateFinalPrice(LoaderService loaderService, int hours) {
        if (loaderService == null) {
            throw new IllegalArgumentException("Услуга грузчика должна быть указана");
        }
        if (hours <= 0) {
            throw new IllegalArgumentException("Количество часов должно быть положительным");
        }

        appliedLoaderService = loaderService;
        return calculateFinalPrice() + loaderService.getHourlyRate() * hours;
    }

    private static double getPriceMultiplier(String size) {
        if (size == null) {
            throw new IllegalArgumentException("Тип фургона должен быть указан");
        }

        return switch (size) {
            case SIZE_SMALL -> SMALL_PRICE_MULTIPLIER;
            case SIZE_MEDIUM -> MEDIUM_PRICE_MULTIPLIER;
            case SIZE_LARGE -> LARGE_PRICE_MULTIPLIER;
            default -> throw new IllegalArgumentException("Неизвестный тип фургона: " + size);
        };
    }

    public String getModel() {
        return model;
    }

    public double getBasePrice() {
        return basePrice;
    }

    public void setBasePrice(double basePrice) {
        validateBasePrice(basePrice);
        this.basePrice = basePrice;
    }

    private static void validateBasePrice(double basePrice) {
        if (!Double.isFinite(basePrice) || basePrice < 0) {
            throw new IllegalArgumentException(
                    "Базовая стоимость должна быть конечным неотрицательным числом");
        }
    }

    public String getSize() {
        return size;
    }

    public void setSize(String size) {
        getPriceMultiplier(size);
        this.size = size;
    }

    public LoaderService getAppliedLoaderService() {
        return appliedLoaderService;
    }
}
