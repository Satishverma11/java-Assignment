interface Animal {

    void sound();
}

class Dog implements Animal {

    public void sound() {
        System.out.println("Dog Barks");
    }
}

public class InterfaceImplementation {

    public static void main(String[] args) {

        Dog obj = new Dog();

        obj.sound();
    }
}