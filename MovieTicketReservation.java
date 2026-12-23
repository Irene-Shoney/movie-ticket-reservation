import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

class Movie {
    final String name;
    final String language;
    final double morningPrice;
    final double afternoonPrice;
    final double eveningPrice;

    Movie(String name, String language, double morningPrice, double afternoonPrice, double eveningPrice) {
        this.name = name;
        this.language = language;
        this.morningPrice = morningPrice;
        this.afternoonPrice = afternoonPrice;
        this.eveningPrice = eveningPrice;
    }

    double getPrice(String showTime) {
        switch (showTime) {
            case "Morning":
                return morningPrice;
            case "Afternoon":
                return afternoonPrice;
            case "Evening":
                return eveningPrice;
            default:
                return 0;
        }
    }
}

class Booking {
    private static int bookingCounter = 1;

    final String bookingId;
    final String userName;
    final String userContact;
    final Movie movie;
    final String showTime;
    int numSeats;

    Booking(String userName, String userContact, Movie movie, String showTime, int numSeats) {
        this.bookingId = "BK" + bookingCounter++;
        this.userName = userName;
        this.userContact = userContact;
        this.movie = movie;
        this.showTime = showTime;
        this.numSeats = numSeats;
    }

    @Override
    public String toString() {
        return "Booking ID: " + bookingId + "\n"
                + "Movie: " + movie.name + "\n"
                + "Show Time: " + showTime + "\n"
                + "User Name: " + userName + "\n"
                + "User Contact: " + userContact + "\n"
                + "Seats: " + numSeats + "\n"
                + "Total Price: ₹" + (numSeats * movie.getPrice(showTime));
    }
}

public class MovieTicketReservation {
    private static final Map<String, List<Movie>> moviesByLanguage = new LinkedHashMap<>();
    private static final Map<String, Booking> bookings = new LinkedHashMap<>();

    public static void main(String[] args) {
        populateMovies();
        try (Scanner scanner = new Scanner(System.in)) {
            while (true) {
                System.out.println("==== Movie Ticket Reservation System ====");
                System.out.println("1. Book Tickets");
                System.out.println("2. Cancel Seats");
                System.out.println("3. Search Booking");
                System.out.println("4. Exit");
                Integer choice = readInteger(scanner, "Choose an option: ");
                if (choice == null) {
                    return;
                }

                switch (choice) {
                    case 1:
                        bookTickets(scanner);
                        break;
                    case 2:
                        cancelSeats(scanner);
                        break;
                    case 3:
                        searchBooking(scanner);
                        break;
                    case 4:
                        System.out.println("Exiting...");
                        return;
                    default:
                        System.out.println("Invalid option. Please try again.");
                }
            }
        }
    }

    private static void populateMovies() {
        moviesByLanguage.put("English", Arrays.asList(
                new Movie("Inception", "English", 400, 600, 1000),
                new Movie("The Dark Knight", "English", 450, 650, 1050),
                new Movie("Avatar", "English", 500, 700, 1100),
                new Movie("Titanic", "English", 550, 750, 1150),
                new Movie("Jurassic Park", "English", 400, 600, 1000),
                new Movie("The Shawshank Redemption", "English", 450, 650, 1050),
                new Movie("Forrest Gump", "English", 500, 700, 1100),
                new Movie("Gladiator", "English", 550, 750, 1150),
                new Movie("The Godfather", "English", 400, 600, 1000),
                new Movie("Fight Club", "English", 450, 650, 1050)
        ));
        moviesByLanguage.put("Telugu", Arrays.asList(
                new Movie("RRR", "Telugu", 400, 600, 1000),
                new Movie("Baahubali: The Conclusion", "Telugu", 450, 650, 1050),
                new Movie("Arjun Reddy", "Telugu", 500, 700, 1100),
                new Movie("Eega", "Telugu", 550, 750, 1150),
                new Movie("Fidaa", "Telugu", 400, 600, 1000),
                new Movie("Magadheera", "Telugu", 450, 650, 1050),
                new Movie("Ala Vaikunthapurramuloo", "Telugu", 500, 700, 1100),
                new Movie("Geetha Govindam", "Telugu", 550, 750, 1150),
                new Movie("Malliswari", "Telugu", 400, 600, 1000),
                new Movie("Yevadu", "Telugu", 450, 650, 1050)
        ));
        moviesByLanguage.put("Malayalam", Arrays.asList(
                new Movie("Drishyam", "Malayalam", 400, 600, 1000),
                new Movie("Kumbalangi Nights", "Malayalam", 450, 650, 1050),
                new Movie("Bangalore Days", "Malayalam", 500, 700, 1100),
                new Movie("Premam", "Malayalam", 550, 750, 1150),
                new Movie("Godha", "Malayalam", 400, 600, 1000),
                new Movie("Maheshinte Prathikaaram", "Malayalam", 450, 650, 1050),
                new Movie("Chola", "Malayalam", 500, 700, 1100),
                new Movie("Uyare", "Malayalam", 550, 750, 1150),
                new Movie("Ishq", "Malayalam", 400, 600, 1000),
                new Movie("Kalyanakkari", "Malayalam", 450, 650, 1050)
        ));
        moviesByLanguage.put("Hindi", Arrays.asList(
                new Movie("Kabir Singh", "Hindi", 400, 600, 1000),
                new Movie("Dilwale Dulhania Le Jayenge", "Hindi", 450, 650, 1050),
                new Movie("3 Idiots", "Hindi", 500, 700, 1100),
                new Movie("Bajrangi Bhaijaan", "Hindi", 550, 750, 1150),
                new Movie("PK", "Hindi", 400, 600, 1000),
                new Movie("Mangal Pandey", "Hindi", 450, 650, 1050),
                new Movie("Dil Chahta Hai", "Hindi", 500, 700, 1100),
                new Movie("Devdas", "Hindi", 550, 750, 1150),
                new Movie("Aashiqui 2", "Hindi", 400, 600, 1000),
                new Movie("Tanu Weds Manu Returns", "Hindi", 450, 650, 1050)
        ));
        moviesByLanguage.put("Tamil", Arrays.asList(
                new Movie("Baahubali: The Beginning", "Tamil", 400, 600, 1000),
                new Movie("Mersal", "Tamil", 450, 650, 1050),
                new Movie("Super Deluxe", "Tamil", 500, 700, 1100),
                new Movie("Aruvi", "Tamil", 550, 750, 1150),
                new Movie("Vada Chennai", "Tamil", 400, 600, 1000),
                new Movie("Sivaji", "Tamil", 450, 650, 1050),
                new Movie("Enthiran", "Tamil", 500, 700, 1100),
                new Movie("Master", "Tamil", 550, 750, 1150),
                new Movie("Asuran", "Tamil", 400, 600, 1000),
                new Movie("Theri", "Tamil", 450, 650, 1050)
        ));
    }

    private static void bookTickets(Scanner scanner) {
        System.out.println("===== Language ======");
        List<String> languages = new ArrayList<>(moviesByLanguage.keySet());
        for (int i = 0; i < languages.size(); i++) {
            System.out.println((i + 1) + ". " + languages.get(i));
        }
        Integer langChoice = readInteger(scanner, "Choose a language: ");
        if (langChoice == null) {
            return;
        }
        if (langChoice < 1 || langChoice > languages.size()) {
            System.out.println("Invalid language selection.");
            return;
        }

        String selectedLanguage = languages.get(langChoice - 1);
        List<Movie> selectedMovies = moviesByLanguage.get(selectedLanguage);
        System.out.println("===== List of Movies in " + selectedLanguage + " =====");
        for (int i = 0; i < selectedMovies.size(); i++) {
            System.out.println((i + 1) + ". " + selectedMovies.get(i).name);
        }
        Integer movieChoice = readInteger(scanner, "Select a movie by number: ");
        if (movieChoice == null) {
            return;
        }
        if (movieChoice < 1 || movieChoice > selectedMovies.size()) {
            System.out.println("Invalid movie selection.");
            return;
        }

        Movie selectedMovie = selectedMovies.get(movieChoice - 1);
        System.out.print("Enter your name: ");
        if (!scanner.hasNextLine()) {
            return;
        }
        String userName = scanner.nextLine().trim();
        System.out.print("Enter your contact information: ");
        if (!scanner.hasNextLine()) {
            return;
        }
        String userContact = scanner.nextLine().trim();
        if (userName.isEmpty() || userContact.isEmpty()) {
            System.out.println("Name and contact information are required.");
            return;
        }

        System.out.println("Select show time:");
        System.out.println("1. Morning (₹" + selectedMovie.morningPrice + ")");
        System.out.println("2. Afternoon (₹" + selectedMovie.afternoonPrice + ")");
        System.out.println("3. Evening (₹" + selectedMovie.eveningPrice + ")");
        Integer timeChoice = readInteger(scanner, "Enter your choice: ");
        if (timeChoice == null) {
            return;
        }
        String showTime;
        switch (timeChoice) {
            case 1:
                showTime = "Morning";
                break;
            case 2:
                showTime = "Afternoon";
                break;
            case 3:
                showTime = "Evening";
                break;
            default:
                System.out.println("Invalid time selection.");
                return;
        }

        Integer numSeats = readInteger(scanner, "Enter number of seats: ");
        if (numSeats == null) {
            return;
        }
        if (numSeats <= 0) {
            System.out.println("Number of seats must be greater than zero.");
            return;
        }

        Booking booking = new Booking(userName, userContact, selectedMovie, showTime, numSeats);
        bookings.put(booking.bookingId, booking);
        System.out.println("Booking successful! Your booking details:");
        System.out.println(booking);
    }

    private static void cancelSeats(Scanner scanner) {
        System.out.print("Enter your booking ID to cancel: ");
        if (!scanner.hasNextLine()) {
            return;
        }
        String bookingId = scanner.nextLine().trim();
        Booking booking = bookings.get(bookingId);
        if (booking == null) {
            System.out.println("Booking ID not found.");
            return;
        }

        Integer seatsToCancel = readInteger(scanner,
                "Enter number of seats to cancel (currently booked: " + booking.numSeats + "): ");
        if (seatsToCancel == null) {
            return;
        }
        if (seatsToCancel <= 0) {
            System.out.println("Number of seats to cancel must be greater than zero.");
        } else if (seatsToCancel >= booking.numSeats) {
            bookings.remove(bookingId);
            System.out.println("Booking cancelled successfully.");
        } else {
            booking.numSeats -= seatsToCancel;
            System.out.println("Seats cancelled successfully. Updated booking details:");
            System.out.println(booking);
        }
    }

    private static void searchBooking(Scanner scanner) {
        System.out.print("Enter your booking ID to search: ");
        if (!scanner.hasNextLine()) {
            return;
        }
        Booking booking = bookings.get(scanner.nextLine().trim());
        if (booking == null) {
            System.out.println("Booking ID not found.");
        } else {
            System.out.println("Booking details:");
            System.out.println(booking);
        }
    }

    private static Integer readInteger(Scanner scanner, String prompt) {
        System.out.print(prompt);
        if (!scanner.hasNextLine()) {
            return null;
        }
        try {
            return Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("Please enter a valid number.");
            return null;
        }
    }
}
