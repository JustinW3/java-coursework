public class Rectangle extends Shape {

    private int length;
    private int width;

    public Rectangle(int l, int w){
        super("Rectangle");
        this.length = l;
        this.width = w;
    }

    public int Area(int value1, int value2){return 0;}

    public int Area(){
        return length * width;
    }

    public int Perimeter(){
        return length * 2 + width * 2;
    }

    public void Display(){
        System.out.println("Type: " + type);
        System.out.printf("Dimensions: %dx%d\n",length,width);
        System.out.println("Area: " + Area());
        System.out.println("Perimeter: " + Perimeter());
        for(int i = 0; i < length; i++){
            for(int j = 0; j < width; j++){
                System.out.print("  *");
            }
            System.out.println();
        }
    }

    @Override
    public String toString() {
        Display();
        return "";
    }

    public int getLength() {
        return length;
    }
    public void setLength(int length) {
        this.length = length;
    }
    public int getWidth() {
        return width;
    }
    public void setWidth(int width) {
        this.width = width;
    }
}
