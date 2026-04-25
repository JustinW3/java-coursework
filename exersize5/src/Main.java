public class Main {
    public static void main(String[] args) {
        int[] csGrades = {85, 92, 78, 88, 95};
        int[] mathGrades = {75, 88, 92, 60, 84};

        Course2 system = new Course2(2);
        System.out.println("Number of grades per course: " + 25);
        system.addCourse(new Math("Math", mathGrades));
        system.addCourse(new ComputerScience("Computer Science", csGrades));


        system.displayCalculations();
    }
}