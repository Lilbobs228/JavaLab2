package billing;
public class LoaderService {
    private final String name;
    private double hourlyRate;

    public LoaderService(String name, double hourlyRate) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Название услуги не может быть пустым");
        }
        this.name = name;
        setHourlyRate(hourlyRate);
    }

    public String getName() {
        return name;
    }

    public double getHourlyRate() {
        return hourlyRate;
    }

    public void setHourlyRate(double hourlyRate) {
        if (!Double.isFinite(hourlyRate) || hourlyRate < 0) {
            throw new IllegalArgumentException(
                    "Почасовая ставка должна быть неотрицательным числом");
        }
        this.hourlyRate = hourlyRate;
    }
}
