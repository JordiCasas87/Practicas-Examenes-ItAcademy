package parent;

public class PetParent {

    private String name;
    private String phoneNumber;
    private int DNI;

    public PetParent(String name, String phoneNumber, int DNI) {
        this.name = name;
        this.phoneNumber = phoneNumber;
        this.DNI = DNI;
    }

    public String getName() {
        return name;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public int getDNI() {
        return DNI;
    }


    @Override
    public String toString() {
        return "PetParent{" +
                "name='" + name + '\'' +
                ", telephone='" + phoneNumber + '\'' +
                ", dni=" + DNI +
                '}';
    }
}
