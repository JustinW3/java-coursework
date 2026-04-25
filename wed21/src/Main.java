import java.util.ArrayList;
import java.util.Random;
public class Main {
    public static void main(String[] args) {

        ArrayList<Employee> employees = new ArrayList<>();
        for (int i = 0; i < 5; i++) {
            Employee e = new Employee();
            employees.add(e);
        }
        for (int i = 0; i < 5; i++) {
        updateEmployee(employees.get(i));
        employees.get(i).Display();;
        }
    }
        public static void updateEmployee(Employee e){
            e.setName("Frank");
            e.setEfficiency(new Random().nextInt(100));
            e.setId("2234454");
            e.setTitle("Software Engineer");
            e.setPay(5550);

            for (int i = 0; i < 5; i++) {
                e.setHours(i, new Random().nextInt(40));
            }
        }
    }

