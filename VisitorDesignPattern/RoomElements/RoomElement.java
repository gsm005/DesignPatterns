package DesignPatterns.VisitorDesignPattern.RoomElements;

import DesignPatterns.VisitorDesignPattern.RoomVisitors.RoomVisitor;

public interface RoomElement {
    void accept(RoomVisitor visitor);
}
