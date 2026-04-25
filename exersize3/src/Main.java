import java.util.Arrays;

public class Main {
        public static void main(String[] args) {
                MathClass mathCourse = new MathClass();
                ComputerScienceClass csCourse = new ComputerScienceClass();

                double[] mathGrades = {78, 90, 51, 55, 86};
                double[] csGrades = {72, 85, 90, 95};

                System.out.println("Grades: " + Arrays.toString(csGrades));
                System.out.println("Course Name: CSC222");
                System.out.println("Final Grade: " + csCourse.calcFinalGrade(csGrades));

                System.out.println();

                System.out.println("Course Name: MTH 161");
                System.out.println("Final Grade: " + mathCourse.calcFinalGrade(mathGrades));

        }

}
/*import java.util.Arrays;imports the arrays class from the package, its used to manipulate arrays.

MathClass mathCourse = new MathClass(); and ComputerScienceClass csCourse = new ComputerScienceClass();: createing instances of the MathClass and ComputerScienceClass classes.

double[] mathGrades = {78, 90, 51, 55, 86}; and double[] csGrades = {72, 85, 90, 95};this line declares and initializes arrays containing grades for math and computer science courses.

System.out.println("Grades: " + Arrays.toString(csGrades)); Prints the grades using Arrays.toString() to convert the array into a string.

System.out.println("Course Name: CSC222");: Prints the name of the computer science course.

System.out.println("Final Grade: " + csCourse.calcFinalGrade(csGrades));: Calculates and prints the final grade for the computer science course using the calcFinalGrade() method of the ComputerScienceClass.

Similar lines are used to print information about the math course. */