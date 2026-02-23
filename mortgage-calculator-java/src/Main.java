import java.text.NumberFormat;

import java.util.Scanner;

import static java.lang.Math.pow;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        NumberFormat currency = NumberFormat.getCurrencyInstance();
        NumberFormat percent = NumberFormat.getPercentInstance();

        System.out.println("Amount of loan:");
        double loan = scanner.nextDouble();

        System.out.println("Annual interest rate:");
        double annualInterest = scanner.nextDouble();
        double monthlyInterest = annualInterest / 100 / 12;

        System.out.println("Period in years:");
        int periodInYears = scanner.nextInt();
        int totalMonths = periodInYears * 12;

        double power = pow(1 + monthlyInterest, totalMonths);
        double numerator = monthlyInterest * power;
        double denominator = power - 1;
        double mortgage = loan * (numerator / denominator);


        String formattedMortgage = currency.format(mortgage);
        System.out.println("Monthly mortgage: " + formattedMortgage);


        scanner.close();


    }

}
