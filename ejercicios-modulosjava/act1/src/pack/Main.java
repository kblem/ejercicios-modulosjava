package pack;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner Sc = new Scanner(System.in);

        System.out.println("--- REGISTRO DE NUEVO LIBRO ---");

        System.out.print("Ingrese el ID del libro: ");
        String idUsuario = Sc.nextLine();

        System.out.print("Ingrese el Autor del libro: ");
        String autorUsuario = Sc.nextLine();

        System.out.print("Ingrese el Año de publicación: ");
        int anioUsuario = Sc.nextInt();

        Libro miLibro = new Libro(idUsuario, autorUsuario, anioUsuario);

        miLibro.mostrarDatos();

        System.out.println("\n--- Verificando requisitos ---");
        miLibro.verificarAntiguedad();

        System.out.println("\n--- Gestión de Préstamos ---");
        System.out.println("¿Desea reservar este libro? (Escriba 1 para SI, 0 para NO): ");
        int respuesta = Sc.nextInt();

        if (respuesta == 1) {
            miLibro.reservar();
        } else {
            System.out.println("Operación cancelada.");
        }

        miLibro.mostrarDatos();
    }
}
