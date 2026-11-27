package DesignPatterns.BridgeDesignPattern;

public class TV implements Device {
    @Override
    public void powerOn() {
        System.out.println("TV powered on.");
    }

    @Override
    public void powerOff() {
        System.out.println("TV powered off.");
    }

    @Override
    public void volumeUp() {
        System.out.println("TV volume up.");
    }

    @Override
    public void volumeDown() {
        System.out.println("TV volume down.");
    }

    @Override
    public void channelUp() {
        System.out.println("TV channel up.");
    }

    @Override
    public void channelDown() {
        System.out.println("TV channel down.");
    }
}
