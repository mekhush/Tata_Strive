class Temperature {
    private double celsius;

    public double getCelsius() {
        return celsius;
    }

    public void setCelsius(double celsius) {
        this.celsius = celsius;
    }

    public double getFahrenheit() {
        return (celsius * 9 / 5) + 32;
    }

    public void TempConvert() {
        System.out.println("The celsius "+this.celsius);
    }
}
public class _3_Temperature_Converter {
    public static void main(String[] args) {
        Temperature temp1 = new Temperature();
        temp1.setCelsius(25.0);
        System.out.println("The Celsius is : "+temp1.getCelsius());
        System.out.println("After Converting Celsius to fahrenheit : "+temp1.getFahrenheit());
    }
}
