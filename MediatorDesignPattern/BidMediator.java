package DesignPatterns.MediatorDesignPattern;

import java.util.*;

public class BidMediator implements Mediator {

    private final Set<Colleague> bidders;
    private int highestBid;
    private Colleague highestBidder;

    public BidMediator() {
        bidders = new LinkedHashSet<>();
        highestBid = 0;
        highestBidder = null;
    }

    public void registerBidder(Colleague bidder) {
        if (bidder == null) {
            throw new IllegalArgumentException("Bidder cannot be null");
        }

        if (bidders.add(bidder)) {
            bidder.setMediator(this);
        }
    }

    @Override
    public void sendBid(Colleague colleague, int bidAmount) {
        if (!bidders.contains(colleague)) {
            throw new IllegalArgumentException("Bidder is not registered with this mediator");
        }
        if (bidAmount <= highestBid) {
            System.out.println("Bid of " + bidAmount + " was rejected. Highest bid is " + highestBid);
            return;
        }

        highestBid = bidAmount;
        highestBidder = colleague;
        System.out.println("Mediator received a bid of amount: " + bidAmount + " from bidder.");
        bidders.forEach(bidder -> {
            if (bidder != colleague) {
                bidder.receiveBidNotification(colleague, bidAmount);
            }
        });
    }

    public int getHighestBid() {
        return highestBid;
    }

    public Colleague getHighestBidder() {
        return highestBidder;
    }
}
