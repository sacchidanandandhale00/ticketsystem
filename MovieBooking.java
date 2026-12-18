package ticketsystem;

class MovieTheatre {

    private int availabletickets = 10;

    public synchronized void Booktickets(String name, int tickets) {
        System.out.println(name + " is trying to book " + tickets + " tickets.");

        if (availabletickets >= tickets) {
            System.out.println("Processing tickets for " + name);

            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }

            availabletickets -= tickets;

            System.out.println("Booking successful for " + name);
            System.out.println("Remaining tickets: " + availabletickets);

        } else {
            System.out.println("Booking failed for " + name + " .Not enough tickets available.");
            System.out.println("Available tickets: " + availabletickets);
        }

    }
}

class User extends Thread {

    private MovieTheatre theatre;
    private int tickets;

    public User(MovieTheatre theatre, String name, int tickets) {
        super(name);
        this.theatre = theatre;
        this.tickets = tickets;
    }
    
    @Override
    public void run() {
        theatre.Booktickets(getName(), tickets);
    }
}

public class MovieBooking {

    public static void main(String[] args) {
        MovieTheatre theatre = new MovieTheatre();
        MovieTheatre theatre2 = new MovieTheatre();

        User user1 = new User(theatre, "Vedant", 2);
        User user2 = new User(theatre, "Sachin", 3);
        User user3 = new User(theatre2, "Pratik", 6);

        user1.start();
        user2.start();
        user3.start();

    }
}