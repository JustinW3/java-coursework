import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Random;




public class Main {
    public static void main(String[] args) {
        int[][] numbers = new int[5][5];
        Random random = new Random();
        Component frame1 = null;
        //JOptionPane.showMessageDialog(frame1, "Eggs are not supposed to be green.");

        Panel p1 = new Panel();
        //String[] a1 = new String[5];
        //a1=["Green", "Red", "Blue", "Yellow", "Purple"]
        Choice ColorChooser = new Choice();
        //ColorChooser.add(x)
        ColorChooser.add("Green");
        ColorChooser.add("Red");
        ColorChooser.add("Blue");
        JOptionPane.showMessageDialog(frame1, ColorChooser);


        for (int row = 0; row < numbers.length; row++)
            for (int col = 0; col < numbers[row].length; col++) {
                numbers[row][col] = random.nextInt(100);
                System.out.print(numbers[row][col] + "\t");

            }
        System.out.println();
    }
}