package exceptions;

public class EmptyRobotList extends RuntimeException {
    public EmptyRobotList(String message) {
        super(message);
    }
}
