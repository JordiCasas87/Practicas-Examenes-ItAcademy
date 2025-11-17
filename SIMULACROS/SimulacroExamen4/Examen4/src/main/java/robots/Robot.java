package robots;

import java.time.LocalDate;
import java.util.Objects;

public abstract class Robot {

    private String name;
    private String constructor;
    private LocalDate fabricAge;
    private LocalDate registerDate;


    public Robot(String name, String constructor, LocalDate fabricAge, LocalDate registerDate) {
        this.name = name;
        this.constructor = constructor;
        this.fabricAge = fabricAge;
        this.registerDate = registerDate;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getConstructor() {
        return constructor;
    }

    public void setConstructor(String constructor) {
        this.constructor = constructor;
    }

    public LocalDate getFabricAge() {
        return fabricAge;
    }

    public void setFabricAge(LocalDate fabricAge) {
        this.fabricAge = fabricAge;
    }

    public LocalDate getRegisterDate() {
        return registerDate;
    }

    public void setRegisterDate(LocalDate registerDate) {
        this.registerDate = registerDate;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Robot robot = (Robot) o;
        return Objects.equals(name, robot.name) && Objects.equals(constructor, robot.constructor) && Objects.equals(fabricAge, robot.fabricAge) && Objects.equals(registerDate, robot.registerDate);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, constructor, fabricAge, registerDate);
    }

    public abstract String getTechnicalDescription();

    @Override
    public String toString() {
        return "Robot{" +
                "name='" + name + '\'' +
                ", constructor='" + constructor + '\'' +
                ", fabricAge=" + fabricAge +
                ", registerDate=" + registerDate +
                '}';
    }
}
