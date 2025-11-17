public class PetParent {

    private final String DNI;
    private String name;
    private int phoneNumber;

    public PetParent(String DNI, String name, int phoneNumber) {
        this.DNI = DNI;
        this.name = name;
        this.phoneNumber = phoneNumber;
    }

    public String getDNI() {
        return DNI;
    }

    public String getName() {
        return name;
    }

    public int getPhoneNumber() {
        return phoneNumber;
    }


}
