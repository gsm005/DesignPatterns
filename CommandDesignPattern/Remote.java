package DesignPatterns.CommandDesignPattern;

import java.util.Stack;
import DesignPatterns.CommandDesignPattern.Commands.ICommand;

public class Remote {
    private Stack<ICommand> commandHistory;
    private ICommand command;

    public Remote() {
        commandHistory = new Stack<>();
    }

    public void setCommand(ICommand command) {
        this.command = command;
    }

    public void pressButton() {
        if(command == null) {
            System.out.println("No command set.");
            return;
        }
        command.execute();
        commandHistory.push(command);
    }

    public void pressUndo() {
        if (!commandHistory.isEmpty()) {
            ICommand lastCommand = commandHistory.pop();
            lastCommand.undo();
        }
    }
}
