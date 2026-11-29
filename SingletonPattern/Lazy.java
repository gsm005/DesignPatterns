package DesignPatterns.SingletonPattern;

public class Lazy {
    private Lazy() {
        System.out.println("Lazy instance created");
    }

    private static class InstanceHolder {
        private static final Lazy INSTANCE = new Lazy();
    }

    public static Lazy getInstance() {
        return InstanceHolder.INSTANCE;
    }
}
