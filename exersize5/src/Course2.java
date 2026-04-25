public class Course2 {
    private Course[] courses;
    private int numCourses;

    public Course2(int maxCourses) {
        courses = new Course[maxCourses];
        numCourses = 0;
    }

    public void addCourse(Course course) {
        if (numCourses < courses.length) {
            courses[numCourses] = course;
            numCourses++;
        } else {
            System.out.println("Cannot add more courses. Course limit reached.");
        }
    }

    public void displayCalculations() {
        for (int i = 0; i < numCourses; i++) {
            courses[i].displayCalculation();
            System.out.println();
        }
    }
}