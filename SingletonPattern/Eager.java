package DesignPatterns.SingletonPattern;

public class Eager {
    private static final Eager INSTANCE = new Eager();

    private Eager() {
        System.out.println("Eager instance created");
    }

    public static Eager getInstance() {
        return INSTANCE;
    }
}
