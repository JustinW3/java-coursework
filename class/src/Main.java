import java.util.Random;
import java.util.Scanner;

public class Main {
    public static  void main(String[] args) {
        Random random = new Random();
        Employee emp = new Employee();

        emp.setName("Frank");
        emp.setpay = 150;
        emp.id = "Fh1234";
        emp.title = "Devolper";
        emp.efficiency = random.nextInt(100);
        System.out.println(emp.getName());
       // emp.Display();

    }
}
