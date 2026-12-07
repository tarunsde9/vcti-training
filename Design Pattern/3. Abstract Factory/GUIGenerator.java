package AbstractFactory;

public class GUIGenerator {
    public static void main(String[] args) {
        GUIFactory factory = new DarkGUIFactory();
        Button button = factory.createButton();
        TextField textField = factory.createTextField();

        button.render();
        textField.render();
    }
}
