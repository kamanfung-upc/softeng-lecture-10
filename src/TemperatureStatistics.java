public class TemperatureStatistics implements WeatherObserver {
    private double min = Double.POSITIVE_INFINITY;
    private double max = Double.NEGATIVE_INFINITY;
    private double sum = 0;
    private int count = 0;

    @Override
    public void update(double temperature, double humidity, double pressure) {
        min = Math.min(min, temperature);
        max = Math.max(max, temperature);
        sum += temperature;
        count++;

        System.out.println("Temperature statistics:");
        System.out.println("Minimum: " + min + " °C");
        System.out.println("Maximum: " + max + " °C");
        System.out.println("Average: " + (sum / count) + " °C");
        System.out.println("Measurements: " + count);
    }
}
