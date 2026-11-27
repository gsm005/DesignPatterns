package DesignPatterns.BridgeDesignPattern;

public class Main {

    public static void main(String[] args) {
        Device tv = new TV();
        Remote remote = new SmartRemote(tv);
        remote.powerOn();
        remote.volumeUp();
        remote.channelUp();
        remote.channelDown();
        remote.volumeDown();
        remote.powerOff();

        Remote basicRemote = new BasicRemote(new Radio());
        basicRemote.powerOn();
        basicRemote.volumeUp();
        basicRemote.channelUp();
        basicRemote.channelDown();
        basicRemote.volumeDown();
        basicRemote.powerOff();
    }
}
