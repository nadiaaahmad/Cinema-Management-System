import java.util.ArrayList;
public class CinemaSystem {
    private ArrayList<Movie> movies;
    private ArrayList<Person> users;
    private ArrayList<Booking> bookings;
    public CinemaSystem() {
        movies = new ArrayList<>();
        users = new ArrayList<>();
        bookings = new ArrayList<>();
    }
    public void startSystem() {
        System.out.println("Cinema System Started.");
    }
    public void searchMovie(String title) {
        for (Movie movie : movies) {
            if (movie.getTitle().equalsIgnoreCase(title)) {
                System.out.println("Movie Found!");
                movie.displayMovie();}}}
    public void saveData() {
        System.out.println("Data Saved.");
    }
    public void addMovie(Movie movie) {
        movies.add(movie);}
    public void addUser(Person user) {
        users.add(user);}
    public void addBooking(Booking booking) {
        bookings.add(booking);
    }}