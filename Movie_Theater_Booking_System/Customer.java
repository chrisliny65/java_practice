public class Customer extends Person {

    public Customer(String name) {
        this.name = name;
    }

    @Override
    public String getRole() {
        return "Customer";
    }
}
