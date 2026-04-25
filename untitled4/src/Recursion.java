public class Main {

    public static void main(String[] args) {
        int decimal = 90;
        Binary(decimal);
    }

    public static void Binary(int decimal) {
        if (decimal > 0) {
            int quotient = decimal / 2;
            int remainder = decimal % 2;
            Binary(quotient);
            System.out.println("Equation: " + decimal + "/2\tresult: " + quotient + "\tremainder: " + remainder);
        }
    }
}