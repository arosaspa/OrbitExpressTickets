public class Main {

    public static void main(String[] args) {
        Message message = new Message();
        Destination destination = new Destination();
        Customer customer = new Customer();

        message.printWelcomeMessage(args);
        destination.selectDestination();
        customer.dataCustomer(destination.getSelectedDestination());
    }
}
