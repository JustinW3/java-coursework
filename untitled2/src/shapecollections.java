import java.util.ArrayList;
import java.util.Random;

public class shapecollections {

    private final ArrayList<Shape> shapes = new ArrayList<>();

    shapecollections(int numberofShapes) {
        Random random = new Random();
        for (int i = 0; i < numberofShapes; i++) {
            int number = random.nextInt(2);
            switch (number) {
                case 0:
                    Rectangle rectangle = new Rectangle(random.nextInt(10) * 2,
                            random.nextInt(10));
                    shapes.add(rectangle);
                case 1:
                    Triangle triangle = new Triangle(random.nextInt(10) * 2);
                    shapes.add(triangle);
                    break;


            }

        }
        public void Display() {
            for (int i = 0; i < shapes.size(); i++) {
                shapes.get(i).Display();

            }

        }
    }
}




