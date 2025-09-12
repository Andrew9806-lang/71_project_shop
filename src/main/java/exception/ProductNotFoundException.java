package exception;

public class ProductNotFoundException extends Exception {
    public ProductNotFoundException(int id) {
        super(String.format("product s id %d ne naiden", id));
    }

    public ProductNotFoundException(String title) {
        super(String.format("product s imenem  %s ne naiden", title));
    }
}


