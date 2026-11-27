package DesignPatterns.BridgeDesignPattern;

public class Radio implements Device {
    @Override
    public void powerOn() {
        System.out.println("Radio is powered on.");
    }

    @Override
    public void powerOff() {
        System.out.println("Radio is powered off.");
    }

    @Override
    public void volumeUp() {
        System.out.println("Radio volume increased.");
    }

    @Override
    public void volumeDown() {
        System.out.println("Radio volume decreased.");
    }

    @Override
    public void channelUp() {
        System.out.println("Radio channel increased.");
    }

    @Override
    public void channelDown() {
        System.out.println("Radio channel decreased.");
    }
}
