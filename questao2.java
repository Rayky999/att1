import java.util.*;
import java.lang.*;
import java.io.*;

// The main method must be in a class named "Main".

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); 

        System.out.print("Digite a temperatura em Celsius: ");
        double celsius = scanner.nextDouble();

        double fahrenheit = (celsius * 9 / 5) + 32;
        double kelvin = celsius + 273.15;

        System.out.println("Conversão em Fahrenheit: " + fahrenheit);
        System.out.println("Conversão em Kelvin: " + kelvin);
    }
}
