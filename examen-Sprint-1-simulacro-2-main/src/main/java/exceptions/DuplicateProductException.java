package exceptions;

public class DuplicateProductException extends RuntimeException {

    public DuplicateProductException() {
        super("Product already exists");
    }
}
