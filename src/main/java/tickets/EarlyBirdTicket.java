package tickets;

public class EarlyBirdTicket extends Ticket {
    private static final double DISCOUNT = 10;

    public EarlyBirdTicket(String eventName, String holderName, double basePrice) {
        super(eventName, holderName, basePrice);
    }

    @Override
    public double calculatePrice() {
        // The price must never go below zero.
        return Math.max(0, getBasePrice() - DISCOUNT);
    }
}
