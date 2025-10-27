import java.util.InputMismatchException;
import java.util.Scanner;

public class Converter {
    public static void main(String[] args) {

        Menu menu = new Menu();
        FindCurrency findCurrency = new FindCurrency();
        int option = 0;

        Scanner scanner = new Scanner(System.in);

        Currency usdRates = findCurrency.getCurrency("USD");
        double arsRate = usdRates.conversion_rates().get("ARS");
        double brlRate = usdRates.conversion_rates().get("BRL");
        double copRate = usdRates.conversion_rates().get("COP");

        System.out.println("Welcome to the Currency Converter!");
        while (option != 7) {
            try {
                menu.display();
                option = scanner.nextInt();
            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Please enter a number between 1 and 7.");
                scanner.next();
                continue;
            }

            if (option == 7) {
                System.out.println("Thank you for using the Currency Converter. Goodbye!");
                break;
            }

            if (option < 1 || option > 7) {
                System.out.println("Invalid option. Please try again.");
                continue;
            }

            System.out.println("Enter the amount to convert");
            double amount = scanner.nextDouble();

            switch (option) {
                case 1 -> {
                    double result = amount * arsRate;
                    System.out.println("You have " + String.format("%.2f", result) + " Argentine Pesos");
                }
                case 2 -> {
                    double result = amount / arsRate;
                    System.out.println("You have " + String.format("%.2f", result) + " Dollars");
                }
                case 3 -> {
                    double result = amount * brlRate;
                    System.out.println("You have " + String.format("%.2f", result) + " Brazilian Reais");
                }
                case 4 -> {
                    double result = amount / brlRate;
                    System.out.println("You have " + String.format("%.2f", result) + " Dollars");
                }
                case 5 -> {
                    double result = amount * copRate;
                    System.out.println("You have " + String.format("%.2f", result) + " Colombian Pesos");
                }
                case 6 -> {
                    double result = amount / copRate;
                    System.out.println("You have " + String.format("%.2f", result) + " Dollars");
                }
            }
        }
    }
}
