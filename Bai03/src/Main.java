interface Button{
    void Buttonrender();
}

interface Checkbox{
    void Checkboxrender();
}

interface UIFactory{
    Button createButton();
    Checkbox createCheckbox();
}

class WinButton implements Button{
    @Override
    public void Buttonrender() {
        System.out.println("Rendering a win's button");
    }
}

class MacButton implements Button{
    @Override
    public void Buttonrender() {
        System.out.println("Rendering a mac's button");
    }
}

class WinCheckbox implements Checkbox{
    @Override
    public void Checkboxrender() {
        System.out.println("Rendering a win's checkbox");
    }
}

class MacCheckbox implements Checkbox{
    @Override
    public void Checkboxrender() {
        System.out.println("Rendering a mac's checkbox");
    }
}

class WinUIFactory implements UIFactory{
    @Override
    public Button createButton() {
        return new WinButton();
    }

    @Override
    public Checkbox createCheckbox() {
        return new WinCheckbox();
    }
}

class MacUIFactory implements UIFactory{
    @Override
    public Button createButton() {
        return new MacButton();
    }

    @Override
    public Checkbox createCheckbox() {
        return new MacCheckbox();
    }
}

class OS{
    private Button button;
    private Checkbox checkbox;

    public OS(UIFactory uiFactory){
        this.button = uiFactory.createButton();
        this.checkbox = uiFactory.createCheckbox();
    }

    public void renderUI(){
        button.Buttonrender();
        checkbox.Checkboxrender();
    }
}
public class Main {
    public static void main(String[] args) {
        UIFactory winUI = new WinUIFactory();
        OS win = new OS(winUI);
        win.renderUI();

        UIFactory macUI = new MacUIFactory();
        OS mac = new OS(macUI);
        mac.renderUI();

    }
}
