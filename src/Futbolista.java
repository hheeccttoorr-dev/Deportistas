// Primero va extends y después implements
public class Futbolista extends Deportista implements Comparable<Futbolista>, Exportable {

    private int goles;

    public Futbolista(String nombre, int goles) {
        super(nombre);
        if (goles < 0) {
            throw new IllegalArgumentException("Los goles no pueden ser negativos");
        }
        this.goles = goles;
    }

    @Override
    public double calcularPuntuacion() {
        return goles * 3;
    }

    // Ordena de más goles a menos
    @Override
    public int compareTo(Futbolista otro) {
        return Integer.compare(otro.goles, this.goles);
    }

    // Nombre y puntuación separados por ;
    @Override
    public String exportar() {
        return getNombre() + ";" + calcularPuntuacion();
    }

    @Override
    public String toString() {
        return getNombre() + " (" + goles + " goles)";
    }
}
