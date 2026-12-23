package tickets;

public class StudentTicket extends Ticket {
    private static final double DISCOUNT = 0.20;

    private final String studentId;

    public StudentTicket(String eventName, String holderName, double basePrice,
                         String studentId) {
        super(eventName, holderName, basePrice);
        this.studentId = studentId;
    }

    public String getStudentId() {
        return studentId;
    }

    @Override
    public double calculatePrice() {
        return getBasePrice() * (1 - DISCOUNT);
    }

    @Override
    public String toString() {
        return "StudentTicket{ticket=" + super.toString()
                + ", studentId='" + studentId + "'}";
    }
}
