package DesignPatterns.BridgeDesignPattern;

public class BasicRemote extends Remote {
    public BasicRemote(Device device) {
        super(device);
    }

    public void powerOn() {
        device.powerOn();
    }

    public void powerOff() {
        device.powerOff();
    }

    public void volumeUp() {
        device.volumeUp();
    }

    public void volumeDown() {
        device.volumeDown();
    }

    public void channelUp() {
        device.channelUp();
    }

    public void channelDown() {
        device.channelDown();
    }
}
