package abstractfactory;

public class AbstractFactoryExample {
    public static void main(String[] args) {
        GUIFactory factory = new WindowsFactory();
        Button button = factory.createButton();
        Checkbox checkbox = factory.createCheckbox();

        button.render();
        checkbox.render();

        factory = new MacFactory();
        Button macButton = factory.createButton();
        Checkbox macCheckbox = factory.createCheckbox();

        macButton.render();
        macCheckbox.render();
    }
}
