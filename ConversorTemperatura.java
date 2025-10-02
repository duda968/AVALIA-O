import java.util.Scanner;

public class ConversorTemperatura {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        //ENTRADA DA TEMPERATURA EM CELSIUS
        System.out.println("25,0°C: ");
        double Celsius = input.nextDouble();

        //CONVERSÕES
        double fahrenheit = (Celsius * 9/5) + 32;
        double kelvin = Celsius + 273.15;

        //SAÍDA FORMATADA
        System.out.printf("Temperatura em Celsius: %. 2f°C\n", Celsius);
        System.out.printf("Temperatura em fahrenheit: %. 2f°F\n", fahrenheit);
        System.out.printf("Temperatura em kelvin: %. 2f°K\n", kelvin);

        input.close();
    }
}
