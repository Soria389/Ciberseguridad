public class SaludoPersonalizado {
    private String nombre;

    // Constructor que acepta un nombre
    public SaludoPersonalizado(String nombre) {
        this.nombre = nombre;
    }

    // Método que devuelve un saludo personalizado
    public String obtenerSaludo() {
        return "¡Hola, " + nombre + "! Bienvenido.";
    }

    // Método principal para probar la clase
    public static void main(String[] args) {
        SaludoPersonalizado saludo = new SaludoPersonalizado("XXxx");
        System.out.println(saludo.obtenerSaludo());
    }
}
