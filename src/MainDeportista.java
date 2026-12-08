import java.util.Arrays;

// Clase de prueba
public class MainDeportista {
    public static void main(String[] args) {

        // Array de futbolistas ordenado por goles
        Futbolista[] futbolistas = {
                new Futbolista("Marcos", 4),
                new Futbolista("Lucía", 12),
                new Futbolista("Sara", 8)
        };
        Arrays.sort(futbolistas);
        System.out.println(Arrays.toString(futbolistas));

        // Array de exportables que mezcla futbolistas y ciclistas
        Exportable[] exportables = {
                new Futbolista("Lucía", 12),    // esperado: Lucía;36.0
                new Ciclista("Pablo", 250.0)    // esperado: Pablo;25.0
        };
        for (Exportable e : exportables) {
            System.out.println(e.exportar());
        }
    }
}
