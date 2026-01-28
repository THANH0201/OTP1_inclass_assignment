public class TemperatureConverter {
    public TemperatureConverter() {
    }

    public double fahrenheitToCelsius(double fahrenheit) {
        return (fahrenheit - 32) * 5 / 9;
    }
    public double celsiusToFahrenheit(double celsius) {
        return (celsius * 9)/ 5 + 32;
    }
    public boolean isExtremeTemperature(double celsius) {
        return celsius < -40 || celsius > 50;
    }
    public static void main(String[] args){
        TemperatureConverter temperatureConverter = new TemperatureConverter();

        System.out.println(temperatureConverter.fahrenheitToCelsius(32));
        System.out.println(temperatureConverter.celsiusToFahrenheit(27));
        System.out.println(temperatureConverter.isExtremeTemperature(27));
    }
}
