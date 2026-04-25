public class Math extends Course {
    public Math(String courseName, int[] grades) {
        super(courseName, grades);
    }

    @Override
    public void displayCalculation() {
        System.out.println("Course: " + courseName);
        int totalGrades = grades.length;
        int sum = 0;
        int max = Integer.MIN_VALUE;
        int min = Integer.MAX_VALUE;
        for (int grade : grades) {
            sum += grade;
            if (grade > max) {
                max = grade;
            }
            if (grade < min) {
                min = grade;
            }
        }
        System.out.println("Highest Grade: " + max);
        System.out.println("Lowest Grade: " + min);
        System.out.println("Average Grade: " + (double) sum / totalGrades);
    }
}