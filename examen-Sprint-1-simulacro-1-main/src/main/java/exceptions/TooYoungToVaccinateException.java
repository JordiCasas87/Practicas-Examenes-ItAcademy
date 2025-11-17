package exceptions;

public class TooYoungToVaccinateException extends  RuntimeException {
    public TooYoungToVaccinateException() {
        super("Pet too young to be vaccinated...");
    }
}
