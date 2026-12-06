package DesignPatterns.VisitorDesignPattern;

import DesignPatterns.VisitorDesignPattern.RoomElements.*;
import DesignPatterns.VisitorDesignPattern.RoomVisitors.*;

public class Main {
    public static void main(String[] args) {
        // Create room elements
        RoomElement singleRoom = new SingleRoomElement();
        RoomElement doubleRoom = new DoubleRoomElement();

        // Create a visitor
        RoomVisitor visitor = new RoomMaintenanceVisitor();

        // Accept the visitor for each room element
        singleRoom.accept(visitor);
        doubleRoom.accept(visitor);
    }
}
