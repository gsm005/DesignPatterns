package DesignPatterns.BridgeDesignPattern;

public class SmartRemote extends Remote {
    public SmartRemote(Device device) {
        super(device);
    }

    @Override
    public void powerOn() {
        device.powerOn();
    }

    @Override
    public void volumeUp() {
        device.volumeUp();
    }

    @Override
    public void volumeDown() {
        device.volumeDown();
    }

    @Override
    public void channelUp() {
        device.channelUp();
    }

    @Override
    public void channelDown() {
        device.channelDown();
    }

    @Override
    public void powerOff() {
        device.powerOff();
    }

    public void voiceControl(String command) {
        System.out.println("Voice command received: " + command);
        // Implement voice control logic here
    }
    
}
