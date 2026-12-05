package DesignPatterns.MediatorDesignPattern;

public class Bidder implements Colleague {
    private final int bidderId;
    private final String bidderName;
    private Mediator mediator;

    public Bidder(int bidderId, String bidderName) {
        if (bidderName == null || bidderName.isBlank()) {
            throw new IllegalArgumentException("Bidder name cannot be blank");
        }

        this.bidderId = bidderId;
        this.bidderName = bidderName;
    }

    @Override
    public void setMediator(Mediator mediator) {
        this.mediator = mediator;
    }

    @Override
    public void sendBid(int bidAmount) {
        if (bidAmount <= 0) {
            throw new IllegalArgumentException("Bid amount must be positive");
        }
        if (mediator == null) {
            throw new IllegalStateException("Bidder is not registered with a mediator");
        }

        mediator.sendBid(this, bidAmount);
    }

    @Override
    public void receiveBidNotification(Colleague sender, int bidAmount) {
        if (sender instanceof Bidder) {
            Bidder bidder = (Bidder) sender;
            System.out.println("Bidder " + this.bidderName + " received a bid of " + bidAmount
                    + " from " + bidder.bidderName);
        } else {
            System.out.println("Bidder " + this.bidderName + " received a bid of " + bidAmount);
        }
    }

    public int getBidderId() {
        return bidderId;
    }

    public String getBidderName() {
        return bidderName;
    }
}
