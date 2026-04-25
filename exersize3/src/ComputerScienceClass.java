public class ComputerScienceClass extends Course {

    @Override
    public double calcFinalGrade(double[] grades) {
        if (grades.length == 0) {
            return 0.0;
        }

        double highestGrade = grades[0];
        for (int i = 1; i < grades.length; i++) {
            if (grades[i] > highestGrade) {
                highestGrade = grades[i];
            }
        }

        return highestGrade;
    }
}
/*public class ComputerScienceClass extends Course a class named ComputerScienceClass which extends the Course class.

@Override: shows that this method overrides a method in the superclass.

public double calcFinalGrade(double[] grades) Overrides the calcFinalGrade() method inherited from the Course class. The method calculates the final grade for the computer science course so it can be printed

if (grades.length == 0) { return 0.0; }: If there are no grades, it returns 0 but its hard coded in

The method then finds the highest grade from the array of grades and returns  */
