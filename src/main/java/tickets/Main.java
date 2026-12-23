package tickets;

public class Main {
    public static void main(String[] args) {
        String event = "Summer Concert";

        Ticket standard = new Ticket(event, "Alice", 50);
        StudentTicket student = new StudentTicket(event, "Bob", 50, "S12345");
        VIPTicket vip = new VIPTicket(event, "Charlie", 50);

        System.out.println("Event: " + standard.getEventName());
        printPrice("Standard Ticket", standard);
        printPrice("Student Ticket", student);
        printPrice("VIP Ticket", vip);
        System.out.println("Student ID: " + student.getStudentId());
        System.out.println("Benefits: " + vip.getBenefits());

        System.out.println();
        System.out.println("Base price check: €80");
        printPrice("Standard Ticket", new Ticket(event, "Alice", 80));
        printPrice("Student Ticket", new StudentTicket(event, "Bob", 80, "S12345"));
        printPrice("VIP Ticket", new VIPTicket(event, "Charlie", 80));

        System.out.println();
        System.out.println("Early bird check: €50 and €7");
        printPrice("Early Bird Ticket", new EarlyBirdTicket(event, "Dana", 50));
        printPrice("Early Bird Ticket", new EarlyBirdTicket(event, "Eoin", 7));
    }

    private static void printPrice(String type, Ticket ticket) {
        System.out.printf("%s - %s: €%.2f%n",
                type, ticket.getHolderName(), ticket.calculatePrice());
    }
}
