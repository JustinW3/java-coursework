import java.util.Objects;

public abstract class Shape {
    @Override
    public boolean equals(Object o) {
    Shape temp = (Shape) o;
        return type.equals(temp.getType());
    }

    @Override
    public int hashCode() {
        return Objects.hash(type);
    }

    protected String type;

    public Shape(String type) {
        this.type = type;
    }

    public int Area(){return 0;}

    public abstract int Area(int value1, int value2);

    public int Perimeter(){return 0;}
    public void Display(){}

    public String getType() { return type;}
    public void setType(String type) { this.type = type;}
}
