package Prototype;

public class Rectangle implements Shape {

    private String color;
    private int position;
    private int length;
    private int breadth;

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

    public int getLength() {
        return length;
    }

    public void setLength(int length) {
        this.length = length;
    }

    public int getBreadth() {
        return breadth;
    }

    public void setBreadth(int breadth) {
        this.breadth = breadth;
    }

    @Override
    public String toString() {
        return "Rectangle{" +
                "color='" + color + '\'' +
                ", position=" + position +
                ", length=" + length +
                ", breadth=" + breadth +
                '}';
    }

    @Override
    public Rectangle clone() {
        Rectangle copied = new Rectangle();

        copied.setColor(this.color);
        copied.setPosition(this.position);
        copied.setLength(this.length);
        copied.setBreadth(this.breadth);

        return copied;
    }
}
