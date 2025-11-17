import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import parent.PetParent;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class PetParentTest {

    private PetParent rawl;

    @BeforeEach
    void init(){
        rawl = new PetParent("Rawl", "L-56738", 605328456);
    }

    @Test
    public void registreNewPetParent_Success(){

        assertAll("petParent",
                () -> assertEquals("Rawl", rawl.getName()),
                () -> assertEquals(605328456, rawl.getDNI()),
                () -> assertEquals("L-56738", rawl.getPhoneNumber())
        );
    }


}
