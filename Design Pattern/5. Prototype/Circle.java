package Prototype;

public class Circle implements Shape {

    private String color;
    private int position;
    private int radius;

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public int getPosition() {
        return position;
    }

    public void setPosition(int position) {
        this.position = position;
    }

    public int getRadius() {
        return radius;
    }

    public void setRadius(int radius) {
        this.radius = radius;
    }

    @Override
    public String toString() {
        return "Circle{" +
                "color='" + color + '\'' +
                ", position=" + position +
                ", radius=" + radius +
                '}';
    }

    @Override
    public Circle clone() {
        Circle copied = new Circle();

        copied.setColor(this.color);
        copied.setPosition(this.position);
        copied.setRadius(this.radius);

        return copied;
    }
}
