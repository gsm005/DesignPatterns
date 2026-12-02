package DesignPatterns.CommandDesignPattern;

import DesignPatterns.CommandDesignPattern.Commands.SetTemperature;
import DesignPatterns.CommandDesignPattern.Commands.TurnOnAC;

public class Main {
    public static void main(String[] args) {
        AC ac=new AC();
        Remote remote=new Remote();

        remote.setCommand(new TurnOnAC(ac));
        remote.pressButton();
        remote.pressUndo();
        remote.setCommand(new SetTemperature(ac, 30));
        remote.pressButton();
        remote.pressUndo();
        remote.pressButton();
        remote.pressUndo();

    }
    
}
