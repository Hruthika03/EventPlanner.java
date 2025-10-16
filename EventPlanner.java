import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

// Event class
class Event {
    String type;
    String venue;
    String caterer;
    String decoration;
    String entertainment;
    double budget;

    Event(String type, String venue, String caterer, String decoration, String entertainment, double budget) {
        this.type = type;
        this.venue = venue;
        this.caterer = caterer;
        this.decoration = decoration;
        this.entertainment = entertainment;
        this.budget = budget;
    }

    @Override
    public String toString() {
        return "Event Type: " + type +
               "\nVenue: " + venue +
               "\nCaterer: " + caterer +
               "\nDecoration: " + decoration +
               "\nEntertainment: " + entertainment +
               "\nEstimated Budget: ₹" + budget + "\n";
    }
}

// Booking class
class EventBooking {
    String clientName;
    Event event;

    EventBooking(String clientName, Event event) {
        this.clientName = clientName;
        this.event = event;
    }

    @Override
    public String toString() {
        return "Client: " + clientName + " | Event: " + event.type + " at " + event.venue;
    }
}

// Main class
public class EventPlanner {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Sample event options
        List<Event> events = new ArrayList<>();
        events.add(new Event("Birthday Party", "Lotus Banquet Hall", "Sweet Treats Catering", "Balloon Decor", "DJ Night", 15000));
        events.add(new Event("Wedding", "Palm Gardens", "Royal Feast Catering", "Floral Theme", "Live Band", 120000));
        events.add(new Event("College Fest", "SRM Auditorium", "Campus Catering", "LED Stage Setup", "Dance Crew", 50000));
        events.add(new Event("Corporate Meet", "Marriott Conference Hall", "Elite Dining", "Minimal Theme", "Guest Speaker", 80000));
        events.add(new Event("Baby Shower", "Blue Orchid Hall", "HomeStyle Catering", "Pastel Decor", "Photo Booth", 25000));

        List<EventBooking> bookings = new ArrayList<>();

        System.out.println("🎉 Welcome to Event Planner!");

        boolean exit = false;
        while (!exit) {
            System.out.println("\nMenu:");
            System.out.println("1. View Available Events");
            System.out.println("2. Search Event by Type");
            System.out.println("3. Book an Event");
            System.out.println("4. View My Bookings");
            System.out.println("5. Exit");
            System.out.print("Choose an option: ");

            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    System.out.println("\n✨ Available Events:");
                    for (Event e : events) {
                        System.out.println(e);
                    }
                    break;

                case 2:
                    System.out.print("Enter event type to search: ");
                    String type = sc.nextLine().toLowerCase();
                    boolean found = false;
                    for (Event e : events) {
                        if (e.type.toLowerCase().contains(type)) {
                            System.out.println("\n✅ Match Found!");
                            System.out.println(e);
                            found = true;
                        }
                    }
                    if (!found) System.out.println("❌ No results found for '" + type + "'");
                    break;

                case 3:
                    System.out.print("Enter your name: ");
                    String clientName = sc.nextLine();
                    System.out.print("Enter event type to book: ");
                    String bookType = sc.nextLine();
                    Event selected = null;
                    for (Event e : events) {
                        if (e.type.equalsIgnoreCase(bookType)) {
                            selected = e;
                            break;
                        }
                    }
                    if (selected != null) {
                        bookings.add(new EventBooking(clientName, selected));
                        System.out.println("✅ Booking confirmed for " + selected.type + " at " + selected.venue);
                    } else {
                        System.out.println("❌ Event not found!");
                    }
                    break;

                case 4:
                    if (bookings.isEmpty()) {
                        System.out.println("No bookings yet!");
                    } else {
                        System.out.println("\n📋 Your Bookings:");
                        for (EventBooking b : bookings) {
                            System.out.println(b);
                        }
                    }
                    break;

                case 5:
                    exit = true;
                    System.out.println("Thank you for using Event Planner!");
                    break;

                default:
                    System.out.println("❌ Invalid option! Try again.");
            }
        }

        sc.close();
    }
}
