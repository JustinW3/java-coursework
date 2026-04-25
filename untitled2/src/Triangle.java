public class Triangle extends Shape{

    private int base;
    private int height;

    public Triangle(int value){
        super("Triangle");
        base = value;
        height = value;
    }

    public void Display(){
        System.out.println("Type: " + type);
        System.out.printf("Dimensions: %dx%dx%d\n",base,height,height);
        System.out.println("Area: " + Area());
        System.out.println("Perimeter: " + Perimeter());
        for(int i = 0; i < base; i++){

            for(int j = base; j >= i; j--){
                System.out.print(" ");
            }

            for(int j = 0; j <= i; j++){
                System.out.print(" *");
            }
            System.out.println();
        }
    }
    public void draw(){
        for(int i = 0; i < base; i++){

            for(int j = base; j >= i; j--){
                System.out.printf(" %s");
            }

            for(int j = 0; j <= i; j++){
                System.out.print(" ");
            }
            System.out.println();
        }
    }



    public int Area(int value1, int value2){return 0;}

    public int Area(){
        return (int) (.5 * height * base);
    }

    public int Perimeter(){
        return height * 2 + base;
    }

    public int getBase() {
        return base;
    }

    public void setBase(int base) {
        this.base = base;
    }

    public int getHeight() {
        return height;
    }

    public void setHeight(int height) {
        this.height = height;
    }
}
