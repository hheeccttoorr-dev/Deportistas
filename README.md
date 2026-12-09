Crea la clase abstracta Deportista con el atributo nombre, un constructor y el método abstracto double calcularPuntuacion(). Crea también la interfaz Exportable con el método String exportar().

•	Futbolista extiende Deportista e implementa Comparable<Futbolista> y Exportable. Tiene el atributo goles (int). Su puntuación es goles * 3 y se ordena de más a menos goles (usa Integer.compare).

•	Ciclista extiende Deportista e implementa Exportable. Tiene el atributo kilometros (double). Su puntuación es kilometros / 10.

•	exportar() devuelve el nombre y la puntuación separados por ;, por ejemplo Lucía;36.0.
 
•	En la declaración de cada clase, extends va antes que implements.

•	Los goles y los kilómetros no pueden ser negativos (IllegalArgumentException).

Clase de prueba: MainDeportista.

1.	Crea un array de tres Futbolista, ordénalo con Arrays.sort y muéstralo con Arrays.toString (redefine toString() para que sea legible).

2.	Crea un array Exportable[] que mezcle futbolistas y ciclistas, y recórrelo mostrando exportar().

3.	Comprueba estos resultados:

Deportista	       Dato	        exportar()
Futbolista Lucía	 12 goles	    Lucía;36.0
Ciclista Pablo	   250.0 km	    Pablo;25.0
