
import org.junit.Test;
import static org.junit.Assert.*;

public class AppTest {
    @Test
    public void testMain() {
        // No es común probar el método main directamente, pero puedes probar la lógica subyacente
        Greeting greeting = new Greeting();
        Farewell farewell = new Farewell();

        assertEquals("Hola, Mundo!", greeting.getMessage());
        assertEquals("Adiós, Mundo!", farewell.getMessage());
    }
}