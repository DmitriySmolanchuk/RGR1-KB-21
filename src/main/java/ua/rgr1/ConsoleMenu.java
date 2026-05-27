package ua.rgr1;

import javax.swing.SwingUtilities;
import java.util.InputMismatchException;
import java.util.Scanner;

/**
 * Клас відповідає за роботу консольного меню.
 */
public class ConsoleMenu {

    private final Scanner scanner;

    public ConsoleMenu() {
        scanner = new Scanner(System.in);
    }

    public void start() {
        int choice;

        System.out.println("РГР №1");
        System.out.println("Базова система для роботи з функціями");

        do {
            printMenu();
            choice = readInt("Ваш вибір: ");

            switch (choice) {
                case 1:
                    calculateFunction();
                    break;
                case 2:
                    calculateDerivative();
                    break;
                case 3:
                    showGraph();
                    break;
                case 4:
                    showExamples();
                    break;
                case 0:
                    System.out.println("Завершення роботи програми.");
                    break;
                default:
                    System.out.println("Невірний пункт меню.");
                    break;
            }
        } while (choice != 0);
    }

    private void printMenu() {
        System.out.println();
        System.out.println("1. Обчислити значення функції f(x)");
        System.out.println("2. Обчислити значення похідної f'(x)");
        System.out.println("3. Побудувати графік функції");
        System.out.println("4. Показати приклади формул");
        System.out.println("0. Вийти");
    }

    private void calculateFunction() {
        Function function = readFunction();
        double x = readDouble("Введіть x: ");

        try {
            double result = function.evaluate(x);
            System.out.println(function);
            System.out.println("f(" + x + ") = " + result);
        } catch (RuntimeException ex) {
            System.out.println("Помилка обчислення: " + ex.getMessage());
        }
    }

    private void calculateDerivative() {
        Function function = readFunction();
        Derivative derivative = new Derivative(function);
        double x = readDouble("Введіть x: ");

        try {
            double result = derivative.derivative(x);
            System.out.println(function);
            System.out.println("f'(" + x + ") = " + result);
        } catch (RuntimeException ex) {
            System.out.println("Помилка обчислення: " + ex.getMessage());
        }
    }

    private void showGraph() {
        Function function = readFunction();

        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new GraphFrame(function);
            }
        });

        System.out.println("Вікно з графіком відкрито.");
    }

    private void showExamples() {
        System.out.println("Приклади формул:");
        System.out.println("x^2");
        System.out.println("x^2+2*x+1");
        System.out.println("sin(x)");
        System.out.println("cos(x)");
        System.out.println("tan(x)");
        System.out.println("sqrt(x)");
        System.out.println("log(x)");
        System.out.println("exp(x)");
    }

    private Function readFunction() {
        System.out.print("Введіть функцію: ");
        String formula = scanner.nextLine();

        return new Function(formula);
    }

    private int readInt(String message) {
        while (true) {
            try {
                System.out.print(message);
                int value = scanner.nextInt();
                scanner.nextLine();
                return value;
            } catch (InputMismatchException ex) {
                scanner.nextLine();
                System.out.println("Потрібно ввести ціле число.");
            }
        }
    }

    private double readDouble(String message) {
        while (true) {
            try {
                System.out.print(message);
                double value = scanner.nextDouble();
                scanner.nextLine();
                return value;
            } catch (InputMismatchException ex) {
                scanner.nextLine();
                System.out.println("Потрібно ввести число.");
            }
        }
    }
}
