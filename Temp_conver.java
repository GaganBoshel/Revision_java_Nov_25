// 4. **Temperature Conversion:** Store temperature in Celsius and convert it into Fahrenheit.
public class Temp_conver {
    public static void main(String[] args) {
        double celsius = 25.0;
        //   Formula: \\(F = (C \times 9/5) + 32\\)
        double fahrenheit = (celsius * 9/5) + 32;
        System.out.println("Temperature Conversion:");
        System.out.println("Celsius: " + celsius + "°C");
        System.out.println("Fahrenheit: " + fahrenheit + "°F");
    }
}
