package DesignPatterns.SingletonPattern;

public class DCLocking {
    //volatile so that updates are shared across threads and not cached locally. Also for ordering of instructions.
    private static volatile DCLocking instance;

    private DCLocking() {
        System.out.println("DCLocking instance created");
    }

    public static DCLocking getInstance() {
        if (instance == null) {
            synchronized (DCLocking.class) {
                if (instance == null) {
                    instance = new DCLocking();
                }
            }
        }
        return instance;
    }
}
