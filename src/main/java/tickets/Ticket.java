package tickets;

public class Ticket {
    private final String eventName;
    private final String holderName;
    private final double basePrice;

    public Ticket(String eventName, String holderName, double basePrice) {
        this.eventName = eventName;
        this.holderName = holderName;
        this.basePrice = basePrice;
    }

    public String getEventName() {
        return eventName;
    }

    public String getHolderName() {
        return holderName;
    }

    public double getBasePrice() {
        return basePrice;
    }

    public double calculatePrice() {
        return basePrice;
    }

    @Override
    public String toString() {
        return "Ticket{eventName='" + eventName + "', holderName='" + holderName
                + "', basePrice=" + basePrice + "}";
    }
}
