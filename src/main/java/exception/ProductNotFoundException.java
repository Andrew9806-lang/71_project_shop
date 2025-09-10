package exception;

public class ProductNotFoundException extends Exception{
    public ProductNotFoundException(int id) {
        super(String.format("product s id %d ne naiden",id));
    }
}
