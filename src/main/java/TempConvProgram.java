import java.util.Scanner;

public class TempConvProgram {

  private static final int OPTION_CELSIUS_TO_FAHRENHEIT = 1;
  private static final int OPTION_FAHRENHEIT_TO_CELSIUS = 2;
  private static final int OPTION_CELSIUS_TO_KELVIN = 3;
  private static final int OPTION_EXIT = 4;

  public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);
    int userChoice = 0;

    while (userChoice != OPTION_EXIT) {
      printMenu();
      userChoice = readMenuChoice(scanner);

      switch (userChoice) {
        case OPTION_CELSIUS_TO_FAHRENHEIT:
          double celsiusForF = readTemperature(scanner, "Celsius");
          double fahrenheitResult = TemperatureConverter.convertCelsiusToFahrenheit(celsiusForF);
          printResult(fahrenheitResult, "°F");
          break;

        case OPTION_FAHRENHEIT_TO_CELSIUS:
          double fahrenheit = readTemperature(scanner, "Fahrenheit");
          double celsiusResult = TemperatureConverter.convertFahrenheitToCelsius(fahrenheit);
          printResult(celsiusResult, "°C");
          break;

        case OPTION_CELSIUS_TO_KELVIN:
          double celsiusForK = readTemperature(scanner, "Celsius");
          double kelvinResult = TemperatureConverter.convertCelsiusToKelvin(celsiusForK);
          printResult(kelvinResult, "K");
          break;

        case OPTION_EXIT:
          System.out.println("Goodbye!");
          break;

        default:
          System.out.println("Invalid choice. Please enter a number between 1 and 4.");
          break;
      }
    }

    scanner.close();
  }

  private static void printMenu() {
    System.out.println("\n--- Temperature Converter ---");
    System.out.println("1. Celsius to Fahrenheit");
    System.out.println("2. Fahrenheit to Celsius");
    System.out.println("3. Celsius to Kelvin");
    System.out.println("4. Exit");
    System.out.print("Choose an option (1-4): ");
  }

  private static int readMenuChoice(Scanner scanner) {
    // Consume invalid tokens safely so the scanner does not enter an infinite loop
    while (!scanner.hasNextInt()) {
      System.out.print("Invalid input. Please enter a number between 1 and 4: ");
      scanner.next();
    }
    return scanner.nextInt();
  }

  private static double readTemperature(Scanner scanner, String unitName) {
    System.out.print("Enter temperature in " + unitName + ": ");
    while (!scanner.hasNextDouble()) {
      System.out.print("Invalid number. Please enter a valid temperature: ");
      scanner.next();
    }
    return scanner.nextDouble();
  }

  private static void printResult(double value, String unitSymbol) {
    System.out.printf("Result: %.2f %s%n", value, unitSymbol);
  }
}