import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class gradeReader {
    public static void main(String[] args) {
        File inputFile = new File("grades.txt");
        File outputFile = new File("report.txt");

        int gradeCount = 0;
        int invalidGradeCount = 0;
        int totalGrade = 0;

        try {
            Scanner scanner = new Scanner(inputFile);
            FileWriter writer = new FileWriter(outputFile);

            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                try {
                    int grade = Integer.parseInt(line);
                    if (grade < 0 || grade > 100) {
                        invalidGradeCount++;
                        writer.write("Out of range.\n");
                    } else {
                        gradeCount++;
                        totalGrade += grade;
                    }
                } catch (NumberFormatException e) {
                    invalidGradeCount++;
                    writer.write("Invalid Grade\n");
                }
            }

            double averageGrade = gradeCount > 0 ? (double) totalGrade / gradeCount : 0;
            System.out.println("***********GRADE RESULTS*************");
            System.out.println("Grade Count: " + gradeCount);
            System.out.println("Invalid Grade Count: " + invalidGradeCount);
            System.out.println("Average Grade: " + averageGrade);

            writer.write("Grade Count: " + gradeCount + "\n");
            writer.write("Invalid Grade Count: " + invalidGradeCount + "\n");
            writer.write("Average Grade: " + averageGrade + "\n");

            scanner.close();
            writer.close();
        } catch (IOException e) {
            System.err.println("An error occurred while processing the file: " + e.getMessage());
        }
    }
}