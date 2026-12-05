package DesignPatterns.MediatorDesignPattern;

public interface Colleague {
    void setMediator(Mediator mediator);
    void sendBid(int bidAmount);
    void receiveBidNotification(Colleague sender, int bidAmount);
}
