package DesignPatterns.CommandDesignPattern.Commands;

import DesignPatterns.CommandDesignPattern.AC;

public class SetTemperature implements ICommand {
    private AC ac;
    private int previousTemperature;
    private int newTemperature;

    public SetTemperature(AC ac, int newTemperature) {
        this.ac = ac;
        this.newTemperature = newTemperature;
    }

    @Override
    public void execute() {
        previousTemperature = ac.getCurrentTemperature();
        ac.setTemperature(newTemperature);
    }

    @Override
    public void undo() {
        ac.setTemperature(previousTemperature);
    }
    
}
