import java.util.*;

class Passenger {
    static int idCounter = 1;
    int id;
    String name;
    int age;
    String preference;
    String allotted;

    Passenger(String name, int age, String preference) {
        this.id = idCounter++;
        this.name = name;
        this.age = age;
        this.preference = preference;
        this.allotted = "";
    }
}

class TicketBooking {

    static int lower = 2;
    static int middle = 2;
    static int upper = 2;
    static int rac = 2;
    static int waiting = 2;

    static List<Passenger> confirmed = new ArrayList<>();
    static Queue<Passenger> racList = new LinkedList<>();
    static Queue<Passenger> waitingList = new LinkedList<>();

    static void bookTicket(Passenger p) {

        if (lower > 0 && p.preference.equalsIgnoreCase("L")) {
            p.allotted = "Lower";
            lower--;
            confirmed.add(p);
        } 
        else if (middle > 0 && p.preference.equalsIgnoreCase("M")) {
            p.allotted = "Middle";
            middle--;
            confirmed.add(p);
        } 
        else if (upper > 0 && p.preference.equalsIgnoreCase("U")) {
            p.allotted = "Upper";
            upper--;
            confirmed.add(p);
        } 
        else if (lower > 0) {
            p.allotted = "Lower";
            lower--;
            confirmed.add(p);
        } 
        else if (middle > 0) {
            p.allotted = "Middle";
            middle--;
            confirmed.add(p);
        } 
        else if (upper > 0) {
            p.allotted = "Upper";
            upper--;
            confirmed.add(p);
        } 
        else if (rac > 0) {
            p.allotted = "RAC";
            rac--;
            racList.add(p);
        } 
        else if (waiting > 0) {
            p.allotted = "Waiting";
            waiting--;
            waitingList.add(p);
        } 
        else {
            System.out.println("No tickets available");
            return;
        }

        System.out.println("Ticket booked successfully. ID: " + p.id + " Seat: " + p.allotted);
    }

    static void cancelTicket(int id) {

        Passenger found = null;

        for (Passenger p : confirmed) {
            if (p.id == id) {
                found = p;
                break;
            }
        }

        if (found == null) {
            System.out.println("Passenger not found");
            return;
        }

        confirmed.remove(found);

        if (found.allotted.equals("Lower")) lower++;
        if (found.allotted.equals("Middle")) middle++;
        if (found.allotted.equals("Upper")) upper++;

        System.out.println("Ticket cancelled for ID: " + id);

        if (!racList.isEmpty()) {
            Passenger p = racList.poll();
            p.allotted = "Confirmed";
            confirmed.add(p);
            rac++;

            if (!waitingList.isEmpty()) {
                Passenger w = waitingList.poll();
                w.allotted = "RAC";
                racList.add(w);
                waiting++;
            }
        }
    }

    static void printStatus() {

        System.out.println("\nConfirmed Tickets:");
        for (Passenger p : confirmed) {
            System.out.println(p.id + " " + p.name + " " + p.allotted);
        }

        System.out.println("\nRAC List:");
        for (Passenger p : racList) {
            System.out.println(p.id + " " + p.name);
        }

        System.out.println("\nWaiting List:");
        for (Passenger p : waitingList) {
            System.out.println(p.id + " " + p.name);
        }
    }
}

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\nRailway Reservation System");
            System.out.println("1. Book Ticket");
            System.out.println("2. Cancel Ticket");
            System.out.println("3. View Status");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter age: ");
                    int age = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter berth preference (L/M/U): ");
                    String pref = sc.nextLine();

                    Passenger p = new Passenger(name, age, pref);
                    TicketBooking.bookTicket(p);
                    break;

                case 2:
                    System.out.print("Enter passenger ID to cancel: ");
                    int id = sc.nextInt();
                    TicketBooking.cancelTicket(id);
                    break;

                case 3:
                    TicketBooking.printStatus();
                    break;

                case 4:
                    System.out.println("Exiting program");
                    return;

                default:
                    System.out.println("Invalid choice");
            }
        }
    }
}

