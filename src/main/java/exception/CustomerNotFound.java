package exception;

public class CustomerNotFound extends Exception {
    public CustomerNotFound(int id) {
        super(String.format("Pokupatel c id %d ne naiden", id));

    }

    public CustomerNotFound(String title) {
        super(String.format("pokupatel  s imenem  %s ne naiden", title));
    }
}
