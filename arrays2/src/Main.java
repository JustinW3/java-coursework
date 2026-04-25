import java.util.Scanner;
/*START
Initialize Scanner object for user input
LOOP
Display menu options:
1. Enter numbers
2. Display entered numbers
3. Find maximum number
4. Calculate sum and average
5. Exit

input for option

SWITCH
CASE 1:
Prompt user to enter numbers
Accept numbers and add them to list
CASE 2:
Display list
CASE 3:
Find maximum number in list and display it
CASE 4:
Calculate sum and average of numbers in list
Display sum and average
CASE 5:
Exit program
DEFAULT:
Display "Invalid"
END LOOP
 */
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double[] array = new double[5];

        System.out.println("Enter 5 numbers");
        for (int i = 0; i < array.length; i++) {
            System.out.print("Enter a number " + (i + 1) + ": ");
            array[i] = scanner.nextDouble();
        }

        while (true) {
            System.out.println("\nMenu:");
            System.out.println("1. Display Numbers");
            System.out.println("2. Display the max number");
            System.out.println("3. Calculate the numbers in the array");
            System.out.println("4. Exit");

            System.out.print("Enter your choice ");
            int choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    for (int i = 0; i < array.length; i++) {
                        double num = array[i];
                        System.out.print(num + " ");
                    }
                    System.out.println();
                    break;
                case 2:
                    double max = array[0];
                    for (int i = 0; i < array.length; i++) {
                        if (array[i] > max) {
                            max = array[i];
                        }
                    }
                    System.out.println("Maximum number: " + max);
                    break;
                case 3:
                    double sum = 0;
                    for (int i = 0; i < array.length; i++) {
                        sum += array[i];
                    }
                    double average = sum / array.length;
                    System.out.println("Average: " + average);
                case 4:
                    System.out.println("Exiting program...");
                    return;
                default:
                    System.out.println("Not Valid");
            }
        }
    }
}