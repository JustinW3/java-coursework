public class MathClass extends Course {
        @Override
        public double calcFinalGrade(double[] grades) {
                if (grades.length == 0) {
                        return 0.0;
                }
                double sum = 0;
                for (double grade : grades) {
                        sum += grade;
                }
                return sum / grades.length;
        }
}/*Almost the same to ComputerScienceClass, this class defines a MathClass that extends the Course class.

@Override is method overriding.

public double calcFinalGrade(double[] grades) Overrides the calcFinalGrade() method inherited from the Course class. This method calculates the final grade for the math course.

If there are no grades, it returns 0.

it calculates the average of all grades and returns it. */