package DesignPatterns.CommandDesignPattern;

public class AC {

    private boolean isOn;
    private int temperature;

    public AC() {
        this.isOn = false;
        this.temperature = 25; // Default temperature
    }

    public void turnOn() {
        this.isOn = true;
        System.out.println("AC is turned ON");
    }
    public void turnOff() {
        this.isOn = false;
        System.out.println("AC is turned OFF");
    }
    public void setTemperature(int temperature) {
        this.temperature = temperature;
        System.out.println("AC temperature is set to " + temperature + " degrees");
    }
    public int getCurrentTemperature() {
        return this.temperature;
    }
    public boolean isOn() {
        return this.isOn;
    }
}
