package tickets;

public class VIPTicket extends Ticket {
    private static final double VIP_CHARGE = 25;

    public VIPTicket(String eventName, String holderName, double basePrice) {
        super(eventName, holderName, basePrice);
    }

    // Every VIP ticket has the same benefits.
    @SuppressWarnings("SameReturnValue")
    public String getBenefits() {
        return "Priority entry and reserved seating";
    }

    @Override
    public double calculatePrice() {
        return getBasePrice() + VIP_CHARGE;
    }
}
