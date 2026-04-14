public class Booking {
    private Customer customer;
    private ShowTime show;
    private int tickets;
    private double total;

    public Booking(Customer customer, ShowTime show, int tickets) {
        this.customer = customer;
        this.show = show;
        this.tickets = tickets;
        this.total = tickets * show.getMovie().getPrice();
    }

    public String getReceipt() {
        return "Customer: " + customer.name +
               "\nMovie: " + show.getMovie().getTitle() +
               "\nTime: " + show.getTime() +
               "\nTickets: " + tickets +
               "\nTotal: " + total;
    }
}
