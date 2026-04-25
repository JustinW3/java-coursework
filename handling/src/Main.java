import java.util.InputMismatchException;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        do {
            try {
                Scanner input = new Scanner(System.in);
                System.out.println("Enter Number: ");
                int number = input.nextInt();
                System.out.println(number);

                if(number > 10){
                    throw new RuntimeException();
                }

            } catch (InputMismatchException e) {
                System.out.println("Bad input");
            } catch (ArrayIndexOutOfBoundsException e) {
                System.out.println("Out of bounds");
            }
            catch(RuntimeException e){
                System.out.println("Number greater than 10");
            }
        }while(true);
    }
}