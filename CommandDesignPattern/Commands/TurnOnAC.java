package DesignPatterns.CommandDesignPattern.Commands;

import DesignPatterns.CommandDesignPattern.AC;

public class TurnOnAC implements ICommand {
    private AC ac;

    public TurnOnAC(AC ac) {
        this.ac = ac;
    }

    @Override
    public void execute() {
        ac.turnOn();
    }

    @Override 
    public void undo() {
        ac.turnOff();
    }
    
}
