import java.util.*;


class Flight {
    private String flightNumber;
    private String source;
    private String destination;
    private int seatsAvailable;

    public Flight(String flightNumber, String source, String destination, int seatsAvailable) {
        this.flightNumber = flightNumber;
        this.source = source;
        this.destination = destination;
        this.seatsAvailable = seatsAvailable;
    }

    public String getFlightNumber() { return flightNumber; }
    public String getSource() { return source; }
    public String getDestination() { return destination; }
    public int getSeatsAvailable() { return seatsAvailable; }

    public boolean bookSeat() {
        if (seatsAvailable > 0) {
            seatsAvailable--;
            return true;
        }
        return false;
    }

    public String toString() {
        return flightNumber + " | " + source + " -> " + destination + " | Seats: " + seatsAvailable;
    }
}


class Passenger {
    private String name;
    private int age;

    public Passenger(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public String getName() { return name; }
    public int getAge() { return age; }
}


class Booking {
    private Passenger passenger;
    private Flight flight;

    public Booking(Passenger passenger, Flight flight) {
        this.passenger = passenger;
        this.flight = flight;
    }

    public String toString() {
        return "Booking: " + passenger.getName() + " (" + passenger.getAge() + " yrs) - Flight " + flight.getFlightNumber();
    }
}


class FlightBookingSystem {
    private List<Flight> flights = new ArrayList<>();
    private List<Booking> bookings = new ArrayList<>();

    public void addFlight(Flight flight) {
        flights.add(flight);
    }

    public void showFlights() {
        System.out.println("\nAvailable Flights:");
        for (Flight f : flights) {
            System.out.println(f);
        }
    }

    public boolean bookTicket(String flightNumber, Passenger passenger) {
        for (Flight f : flights) {
            if (f.getFlightNumber().equals(flightNumber) && f.bookSeat()) {
                Booking booking = new Booking(passenger, f);
                bookings.add(booking);
                System.out.println("\n✅ Booking Successful!");
                System.out.println(booking);
                return true;
            }
        }
        System.out.println("\nBooking Failed! Flight not found or no seats available.");

        return false;
    }
}


public class FBS {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        FlightBookingSystem system = new FlightBookingSystem();

        // Sample flights
        system.addFlight(new Flight("AI101", "Chennai", "Delhi", 3));
        system.addFlight(new Flight("AI202", "Bangalore", "Mumbai", 2));
        system.addFlight(new Flight("AI303", "Hyderabad", "Kolkata", 1));

        int choice;
        do {
            System.out.println("\n--- Flight Booking System ---");
            System.out.println("1. Show Flights");
            System.out.println("2. Book Ticket");
            System.out.println("3. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    system.showFlights();
                    break;
                case 2:
                    sc.nextLine(); // clear buffer
                    System.out.print("Enter Passenger Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Age: ");
                    int age = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Flight Number: ");
                    String flightNumber = sc.nextLine();

                    Passenger p = new Passenger(name, age);
                    system.bookTicket(flightNumber, p);
                    break;
                case 3:
                    System.out.println("Exiting... Thank you!");
                    break;
                default:
                    System.out.println("Invalid choice!");
            }
        } while (choice != 3);

        sc.close();
    }
}
