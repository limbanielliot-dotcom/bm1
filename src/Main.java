//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.

import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Locale.setDefault(Locale.US);

        Scanner scanner = new Scanner(System.in);


        System.out.print("Enter height in meters (e.g., 1.75): ");
        float height = scanner.nextFloat();

        System.out.print("Enter weight in kilograms (e.g., 70): ");
        float weight = scanner.nextFloat();


        float heightSquared = (float) Math.pow(height, 2);
        float bmi = weight/ heightSquared;


        String category;
        if (bmi == 0) {
            category = "Invalid BMI (zero height)";
        } else if (bmi < 16.00) {
            category = "starvation";
        } else if (bmi >= 16.00 && bmi <= 16.99) {
            category = "emaciation";
        } else if (bmi >= 17.00 && bmi <= 18.49) {
            category = "underweight";
        } else if (bmi >= 18.50 && bmi <= 22.99) {
            category = "normal, low range";
        } else if (bmi >= 23.00 && bmi <= 24.99) {
            category = "normal, high range";
        } else if (bmi >= 25.00 && bmi <= 27.49) {
            category = "overweight, low range";
        } else if (bmi >= 27.50 && bmi <= 29.99) {
            category = "overweight, high range";
        } else if (bmi >= 30.00 && bmi <= 34.99) {
            category = "1st degree obesity";
        } else if (bmi >= 35.00 && bmi <= 39.99) {
            category = "2nd degree obesity";
        } else { // bmi >= 40.00
            category = "extreme obesity";
        }


        System.out.printf("BMI: %.2f%n", bmi);
        System.out.println("Category: " + category);

        scanner.close();
    }
}
