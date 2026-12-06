package DesignPatterns.VisitorDesignPattern.RoomElements;

import DesignPatterns.VisitorDesignPattern.RoomVisitors.RoomVisitor;

public class DoubleRoomElement implements RoomElement {

    @Override
    public void accept(RoomVisitor visitor) {
        visitor.visit(this);
    }

}
