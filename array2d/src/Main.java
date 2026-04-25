import java.util.Random;

public class Main {
    public static int size = 20;
    public static char dots = '.';
    public static char treasure = 'X';

    public static void main(String[] args) {
        char[][] map = createMap();
        randoTreasure(map);
        displayMap(map);
        displayTreasure(map);
    }

    public static char[][] createMap() {
        char[][] map = new char[size][size];
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                map[i][j] = dots;
            }
        }
        return map;
    }
//randoTreasure creates a random number, then it picks a random x and a random y
    // then the random x and y are assigned to treasure
    public static void randoTreasure(char[][] map) {
        Random random = new Random();
        int x = random.nextInt(size);
        int y = random.nextInt(size);
        map[x][y] = treasure;
    }
/* DisplayMap is my method to display the outline of the map.
it starts a nested loop with variable i being the rows and
j being the columns of the map array
*/
    public static void displayMap(char[][] map) {
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                System.out.print(map[i][j] + " ");
            }
            System.out.println();
        }
    }
/*
In my method displayTreasure I have a nested for loop to find the X
It finds the X by checking I and J's postitions
then it prints it using sout and adding i and j at the end
 */
    public static void displayTreasure(char[][] map) {
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                if (map[i][j] == treasure) {
                    System.out.println("The treasure is located at: (" + i + ", " + j + ")");
                    return;
                }
            }
        }
    }
}