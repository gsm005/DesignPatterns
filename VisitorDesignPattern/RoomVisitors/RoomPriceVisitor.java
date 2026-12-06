package DesignPatterns.VisitorDesignPattern.RoomVisitors;

import DesignPatterns.VisitorDesignPattern.RoomElements.*;

public class RoomPriceVisitor implements RoomVisitor {

    @Override 
    public void visit(SingleRoomElement room) {
        System.out.println("Price of Single Room: $100");
    }

    @Override 
    public void visit(DoubleRoomElement room) {
        System.out.println("Price of Double Room: $150");
    }
}
