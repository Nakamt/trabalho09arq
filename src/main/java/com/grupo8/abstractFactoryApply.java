package com.grupo8;

interface Button {
    void render();
}

interface TextField {
    void render();
}

interface Checkbox {
    void render();
}


// COMPONENTES DO TEMA CLARO
class LightButton implements Button {
    @Override
    public void render() {
        System.out.println("Renderizando Botão com fundo branco");
    }
}

class LightTextField implements TextField {
    @Override
    public void render() {
        System.out.println("Renderizando Caixa de Texto com borda cinza clara");
    }
}

class LightCheckbox implements Checkbox {
    @Override
    public void render() {
        System.out.println("Renderizando Checkbox com tema claro");
    }
}


// COMPONENTES DO TEMA ESCURO
class DarkButton implements Button {
    @Override
    public void render() {
        System.out.println("Renderizando Botão com fundo cinza escuro");
    }
}

class DarkTextField implements TextField {
    @Override
    public void render() {
        System.out.println("Renderizando Caixa de Texto com borda cinza escura");
    }
}

class DarkCheckbox implements Checkbox {
    @Override
    public void render() {
        System.out.println("Renderizando Checkbox com tema escuro");
    }
}


// ABSTRACT FACTORY
interface UIComponentFactory {
    Button createButton();
    TextField createTextField();
    Checkbox createCheckbox();
}


// FACTORY DO TEMA CLARO
class LightThemeFactory implements UIComponentFactory {
    @Override
    public Button createButton() {
        return new LightButton();
    }

    @Override
    public TextField createTextField() {
        return new LightTextField();
    }

    @Override
    public Checkbox createCheckbox() {
        return new LightCheckbox();
    }
}


// FACTORY DO TEMA ESCURO
class DarkThemeFactory implements UIComponentFactory {
    @Override
    public Button createButton() {
        return new DarkButton();
    }

    @Override
    public TextField createTextField() {
        return new DarkTextField();
    }

    @Override
    public Checkbox createCheckbox() {
        return new DarkCheckbox();
    }
}


// APPLICATION
class Application {
    private Button button;
    private TextField textField;
    private Checkbox checkbox;

    public Application(UIComponentFactory factory) {
        button = factory.createButton();
        textField = factory.createTextField();
        checkbox = factory.createCheckbox();
    }

    public void renderUI() {
        button.render();
        textField.render();
        checkbox.render();
    }
}


// MAIN
public class abstractFactoryApply {
    public static void main(String[] args) {
        System.out.println("=== Tema Claro ===");
        UIComponentFactory lightFactory = new LightThemeFactory();
        Application appClaro = new Application(lightFactory);
        appClaro.renderUI();

        System.out.println();

        System.out.println("=== Tema Escuro ===");
        UIComponentFactory darkFactory = new DarkThemeFactory();
        Application appEscuro = new Application(darkFactory);
        appEscuro.renderUI();
    }
}