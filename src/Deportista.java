// Clase abstracta Deportista
public abstract class Deportista {

    private String nombre;

    public Deportista(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }

    // Cada deportista calcula su puntuación a su manera
    public abstract double calcularPuntuacion();
}
