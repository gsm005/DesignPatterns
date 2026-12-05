package DesignPatterns.MediatorDesignPattern;

public class Main {
   
    public static void main(String[] args) {
        Bidder bidder1= new Bidder(1, "mehrgs");
        Bidder bidder2= new Bidder(2, "kush");
        Bidder bidder3= new Bidder(3, "demon");
        BidMediator mediator = new BidMediator();

        mediator.registerBidder(bidder1);
        mediator.registerBidder(bidder2);
        mediator.registerBidder(bidder3);
        bidder1.sendBid(100);
    }
}
