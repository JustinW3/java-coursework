public class ComputerScience extends Course {
    public ComputerScience(String courseName, int[] grades) {
        super(courseName, grades);
    }

    @Override
    public void displayCalculation() {
        System.out.println("Course: " + courseName);
        int totalGrades = grades.length;
        int[] gradeCount = new int[5];
        for (int grade : grades) {
            if (grade >= 90) {
                gradeCount[0]++;
            } else if (grade >= 80) {
                gradeCount[1]++;
            } else if (grade >= 70) {
                gradeCount[2]++;
            } else if (grade >= 60) {
                gradeCount[3]++;
            } else {
                gradeCount[4]++;
            }
        }
        System.out.println("A Percentage: " + (double) gradeCount[0] / totalGrades * 100 + "%");
        System.out.println("B Percentage: " + (double) gradeCount[1] / totalGrades * 100 + "%");
        System.out.println("C Percentage: " + (double) gradeCount[2] / totalGrades * 100 + "%");
        System.out.println("D Percentage: " + (double) gradeCount[3] / totalGrades * 100 + "%");
        System.out.println("F Percentage: " + (double) gradeCount[4] / totalGrades * 100 + "%");
    }
}
