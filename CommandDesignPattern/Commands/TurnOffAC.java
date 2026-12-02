package DesignPatterns.CommandDesignPattern.Commands;

import DesignPatterns.CommandDesignPattern.AC;

public class TurnOffAC implements ICommand{
    private AC ac;
    
    public TurnOffAC(AC ac) {
        this.ac = ac;
    }

    @Override
    public void execute() {
        ac.turnOff();
    }

    @Override 
    public void undo() {
        ac.turnOn();
    }


}
