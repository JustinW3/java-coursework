import java.util.Scanner;
public class students {
    private String name;
    private String year;
    private String major;
    private double gpa;

    public void setname(String name) {
        this.name = name;
    }

    public void setyear(String year) {
        this.year = year;
    }

    public void setmajor(String major) {
        this.major = major;
    }

    public void setgpa(double gpa) {
        this.gpa = gpa;
    }
    public String getname() {
        return name;
    }

    public String getyear() {
        return year;
    }

    public String getmajor() {
        return major;
    }

    public double getgpa() {
        return gpa;
    }
    public int checkMoney() {
        int scholarshipAmount = 0;

        if ("Freshman".equals(year)) {
            if (gpa >= 3.5 || major.toLowerCase().equals("computer science") || major.toLowerCase().equals("cs")) {
                scholarshipAmount = 1000;
            }
        } else if ("Sophomore".equals(year)) {
            if (gpa >= 4.0) {
                scholarshipAmount = 5000;
            } else if (gpa >= 3.0 && (major.toLowerCase().equals("computer science") || major.toLowerCase().equals("cs"))) {
                scholarshipAmount = 1000;
            }
        } else if ("Junior".equals(year)) {
            if (gpa >= 3.5) {
                scholarshipAmount = 5000;
            } else if (gpa >= 3.0 && (major.toLowerCase().equals("computer science") || major.toLowerCase().equals("cs"))) {
                scholarshipAmount = 1000;
            }
        } else if ("Senior".equals(year)) {
            if (gpa >= 4.0 || major.toLowerCase().equals("computer science") || major.toLowerCase().equals("cs")) {
                scholarshipAmount = 10000;
            }
        }

        return scholarshipAmount;

    }
}

