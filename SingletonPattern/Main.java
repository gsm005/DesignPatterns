package DesignPatterns.SingletonPattern;

public class Main {
    public static void main(String[] args) {
        Eager eager = Eager.getInstance();
        Lazy lazy = Lazy.getInstance();
        SynchronizedSingleton synchronizedSingleton = SynchronizedSingleton.getInstance();
        DCLocking dcLocking = DCLocking.getInstance();
    }
}