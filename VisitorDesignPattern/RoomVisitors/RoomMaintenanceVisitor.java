package DesignPatterns.VisitorDesignPattern.RoomVisitors;

import DesignPatterns.VisitorDesignPattern.RoomElements.*;

public class RoomMaintenanceVisitor implements RoomVisitor {

    @Override 
    public void visit(SingleRoomElement room) {
        System.out.println("Performing maintenance on single room.");
    }

    @Override 
    public void visit(DoubleRoomElement room) {
        System.out.println("Performing maintenance on double room.");
    }
}
