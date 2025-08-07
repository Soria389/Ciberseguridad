import org.junit.Test;
import static org.junit.Assert.assertEquals;

public class SaludoPersonalizadoTest {

    @Test
    public void testObtenerSaludoConNombre() {
        SaludoPersonalizado saludo = new SaludoPersonalizado("XXxx");
        String resultado = saludo.obtenerSaludo();
        assertEquals("¡Hola, XXxx! Bienvenido.", resultado);
    }

    @Test
    public void testObtenerSaludoConNombreVacio() {
        SaludoPersonalizado saludo = new SaludoPersonalizado("");
        String resultado = saludo.obtenerSaludo();
        assertEquals("¡Hola, ! Bienvenido.", resultado);
    }

    @Test
    public void testObtenerSaludoConNombreNulo() {
        SaludoPersonalizado saludo = new SaludoPersonalizado(null);
        String resultado = saludo.obtenerSaludo();
        assertEquals("¡Hola, null! Bienvenido.", resultado);
    }

    @Test
    public void testObtenerSaludoConEspacios() {
        SaludoPersonalizado saludo = new SaludoPersonalizado("   ");
        String resultado = saludo.obtenerSaludo();
        assertEquals("¡Hola,    ! Bienvenido.", resultado);
    }
}