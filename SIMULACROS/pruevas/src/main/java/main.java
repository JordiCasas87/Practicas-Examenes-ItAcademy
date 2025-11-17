import java.util.ArrayList;
import java.util.List;

public class main {

    public static void main(String[] args) {

        List<String> animales = new ArrayList<>(List.of("perro", "gato", "loro"));

       animales.replaceAll(animal -> animal.toUpperCase());

        System.out.println(animales);
        //Salida:[PERRO, GATO, LORO]


        

    }
}
