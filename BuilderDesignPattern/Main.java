package DesignPatterns.BuilderDesingPattern;

public class Main {
    public static void main(String[] args) {
        Computer computer = new Computer.Builder("Intel i7",16)
                .setStorage(512)
                .setOS("Windows 10")
                .setGraphicsCard("NVIDIA GTX 1660")
                .setWifiEnabled(true)
                .build();

        System.out.println("Computer built with the following specifications:");
        System.out.println("CPU: " + computer.getCpu());
        System.out.println("RAM: " + computer.getRam() + " GB");
        System.out.println("Storage: " + computer.getStorage() + " GB");
        System.out.println("OS: " + computer.getOS());
        System.out.println("Graphics Card: " + computer.getGraphicsCard());
        System.out.println("WiFi Enabled: " + computer.getWifiEnabled());
    }
}
