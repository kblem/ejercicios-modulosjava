package pack;

public class Libro {

    String isbn;
    String escritor;
    boolean enEstanteria;
    int anioEdicion;

    public Libro(String isbn, String escritor, int anioEdicion) {
        this.isbn = isbn;
        this.escritor = escritor;
        this.anioEdicion = anioEdicion;
        this.enEstanteria = true;
    }

    public void asignarPrestamo() {
        if (this.enEstanteria) {
            this.enEstanteria = false;
            System.out.println("\n>> BIBLIOTECA: Préstamo registrado correctamente.");
        } else {
            System.out.println("\n>> BIBLIOTECA: Error, este ejemplar ya se encuentra prestado.");
        }
    }

    public void chequearCriterioAntiguedad() {
        int calendarioActual = 2025;
        int tiempoVida = calendarioActual - this.anioEdicion;

        System.out.println("Años desde su edición: " + tiempoVida);
        
        if (tiempoVida > 5) {
            System.out.println("-> ELEGIBLE: El libro cumple con el tiempo mínimo para préstamo externo.");
        } else {
            System.out.println("-> RESTRINGIDO: Es una edición muy reciente, solo consulta en sala.");
        }
    }
    
    public void imprimirFichaTecnica() {
        System.out.println("\n*** DETALLE BIBLIOGRÁFICO ***");
        System.out.println("Código ISBN: " + isbn);
        System.out.println("Escritor: " + escritor);
        System.out.println("Año de Edición: " + anioEdicion);
        System.out.println("Situación actual: " + (enEstanteria ? "Disponible para llevar" : "Ocupado"));
    }
}
