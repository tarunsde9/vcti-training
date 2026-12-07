package Prototype;

public class GraphicsEditorApp {
    public static void main(String[] args) {

        Circle c1 = new Circle();
        c1.setRadius(9);
        c1.setPosition(123);
        c1.setColor("yellow");

        Circle c2 = c1.clone();
        c2.setPosition(321);

        System.out.println(c1);
        System.out.println(c2);

        Rectangle r1 = new Rectangle();
        r1.setPosition(456);
        r1.setColor("blue");
        r1.setLength(6);
        r1.setBreadth(9);

        Rectangle r2 = r1.clone();
        r2.setPosition(654);

        System.out.println(r1);
        System.out.println(r2);
    }
}
