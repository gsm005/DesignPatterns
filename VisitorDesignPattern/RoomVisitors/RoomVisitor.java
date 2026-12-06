package DesignPatterns.VisitorDesignPattern.RoomVisitors;

import DesignPatterns.VisitorDesignPattern.RoomElements.*;

public interface RoomVisitor {
    void visit(SingleRoomElement room);
    void visit(DoubleRoomElement room);
}
