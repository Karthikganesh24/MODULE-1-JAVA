# Ex.No:4(D) DESIGN PATTERN -- ABSTRACT FACTORY

## QUESTION:
You’re creating a cross-platform UI tool using the Abstract Factory pattern. Implement factories to create Button and Checkbox for "dark" and "light" themes. Let the user choose the theme, then generate UI components and display their types

For example:

Input	Result
dark
Dark Button created
Dark Checkbox created


## AIM:
To implement the Abstract Factory Design Pattern in Java to create related UI components (Button and Checkbox) for different themes, such as Dark and Light.

## ALGORITHM :
1. Create a Button interface with a method to display the button type.
2. Create a Checkbox interface with a method to display the checkbox type.
3. Implement Dark and Light Button classes.
4. Implement Dark and Light Checkbox classes.
5. Create an abstract GUIFactory interface with methods to create Button and Checkbox objects.
6. Implement DarkFactory and LightFactory to create their respective components.
7. Read the theme from the user.
8. Select the appropriate factory based on the theme.
9. Generate and display the Button and Checkbox components.
10. If the theme is invalid, display Invalid theme.


## PROGRAM:
 ```
import java.util.*;

interface Button {
    void render();
}

interface Checkbox {
    void render();
}

class DarkButton implements Button {
    @Override
    public void render() {
        System.out.println("Dark Button created");
    }
}

class DarkCheckbox implements Checkbox {
    @Override
    public void render() {
        System.out.println("Dark Checkbox created");
    }
}

class LightButton implements Button {
    @Override
    public void render() {
        System.out.println("Light Button created");
    }
}

class LightCheckbox implements Checkbox {
    @Override
    public void render() {
        System.out.println("Light Checkbox created");
    }
}

interface GUIFactory {
    Button createButton();
    Checkbox createCheckbox();
}

class DarkThemeFactory implements GUIFactory {
    @Override
    public Button createButton() {
        return new DarkButton();
    }

    @Override
    public Checkbox createCheckbox() {
        return new DarkCheckbox();
    }
}

class LightThemeFactory implements GUIFactory {
    @Override
    public Button createButton() {
        return new LightButton();
    }

    @Override
    public Checkbox createCheckbox() {
        return new LightCheckbox();
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNext()) return;

        String themeName = sc.next().trim();
        GUIFactory factory;

        if (themeName.equalsIgnoreCase("dark")) {
            factory = new DarkThemeFactory();
        } else if (themeName.equalsIgnoreCase("light")) {
            factory = new LightThemeFactory();
        } else {
            System.out.println("Invalid theme");
            sc.close();
            return;
        }

        Button button = factory.createButton();
        Checkbox checkbox = factory.createCheckbox();

        button.render();
        checkbox.render();

        sc.close();
    }
}
```

## OUTPUT:

![alt text](image.png)

## RESULT:
Thus, the Abstract Factory Design Pattern was successfully implemented in Java to create Button and Checkbox objects for Dark and Light themes.