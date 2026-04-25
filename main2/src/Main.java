import java.util.Random;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        AddNumbers(5,9);

        int num1 = 5;
        System.out.println("Value during method call: " + num1);
        num1 = SubtractNumbers(num1,9);
        System.out.println("Value after method call: " + num1);

        //System.out.println("Enter Number: ");

        //int number = input.nextInt();

        //Random random = new Random();
       // int []arr = new int[5];

        //for(int i = 0; i < arr.length; i++)
       // {
        //    arr[i] = random.nextInt(100);
        //    System.out.println(arr[i]);
       // }
        //Generate a number 0-100
        //number = random.nextInt(0,100);
       // System.out.println(number);

        //switch(number){
            //case 0:
                //System.out.println("ZERO");
                //break;
            //case 1:
                //System.out.println("One");
               // break;
            //case 2:
               // System.out.println("Two");
              //  break;
            //default:
               // System.out.println("Not Available");


        }
       // addnumbers together
       // requries two numbers
       // result of 2 numbers added are displayed
    public static void AddNumbers(int num1, int num2) {
        System.out.println(num1 + num2);
    }

    /**
     * @pre - N/A
     * @post - result of 2 numbers subtracted
     */
    public static int SubtractNumbers(int num1, int num2) {
        num1 = num1 - num2;
        System.out.println("Value during method call: " + num1);
        return num1 - num2;

    }
        }
