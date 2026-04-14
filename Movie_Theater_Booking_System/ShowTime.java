public class ShowTime {
    private Movie movie;
    private String time;
    private int availableSeats;

    public ShowTime(Movie movie, String time, int seats) {
        this.movie = movie;
        this.time = time;
        this.availableSeats = seats;
    }

    public boolean bookSeats(int seats) {
        if (seats <= availableSeats) {
            availableSeats -= seats;
            return true;
        }
        return false;
    }

    public Movie getMovie() {
        return movie;
    }

    public String getTime() {
        return time;
    }

    public int getAvailableSeats() {
        return availableSeats;
    }
}
