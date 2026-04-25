import java.sql.SQLOutput;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        String name;
        String num1;
        float num2;
        double num3;
        double num4;
        double num5;

        Scanner input = new Scanner(System.in);


        System.out.println("Name: ");
        name = input.nextLine();

        System.out.println("Enter College Major:");
        num1 = input.nextLine();

        System.out.println("Enter Height:");
        num2 = input.nextFloat();

        System.out.println("Enter Weight:");
        num3 = input.nextDouble();

        System.out.println("Courses Taken: ");
        num5 = input.nextDouble();

        System.out.println("Courses Remaining:");
        num4 = input.nextDouble();
        double bmi = 703 * num3 / (num2 * num2);

        float percentage = (float) ((num5 / (num4 + num5)) * 100);
        int feet = (int) num2 / 12;
        if (name == ""){
            name = "Justin";
        }
        System.out.printf("Name: \t\t%s\n", name);
        System.out.printf("Major: \t\t%s\n", num1);
        System.out.printf("Height: \t%d'%.0f\n", feet, num2 % 12 );
        System.out.printf("Your Bmi: \t%.1f\n", bmi);
        System.out.printf("Course Completion Percentage: %.2f%% ", percentage);
//This program takes  input for a person's name, college major, height, weight, completed courses, and remaining courses.
// It then calculates the BMI based on the provided height and weight.
//If the user doesn't provide a name, it defaults to "Justin." just a little something for fun
// Finally, it prints out the user's name, major, formatted height, BMI, and course completion percentage.
// The program utilizes a Scanner to handle input from the user.
// And of course the program uses a Scanner to use input from the user.
    }
}