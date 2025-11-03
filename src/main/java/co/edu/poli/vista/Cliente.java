package co.edu.poli.vista;

import java.util.InputMismatchException;
import java.util.Scanner;

import co.edu.poli.modelo.Obra;
import co.edu.poli.servicios.ObraServicio;

public class Cliente {

    public static void main(String[] args) {

 /*       Scanner sc = new Scanner(System.in);
        ObraServicio servicio = new ObraServicio();
        int opcion = -1;

        do {
            System.out.println("\n===== 🎨 CRUD DE OBRAS DE ARTE =====");
            System.out.println("1. Agregar obra");
            System.out.println("2. Listar obras");
            System.out.println("3. Editar obra");
            System.out.println("4. Eliminar obra");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opción: ");

            try {
                opcion = sc.nextInt();
                sc.nextLine(); // limpiar buffer

                switch (opcion) {
                    case 1 -> agregarObra(sc, servicio);
                    case 2 -> servicio.listarObras();
                    case 3 -> editarObra(sc, servicio);
                    case 4 -> eliminarObra(sc, servicio);
                    case 0 -> System.out.println("👋 Saliendo del programa...");
                    default -> System.out.println("❌ Opción inválida. Intente nuevamente.");
                }

            } catch (InputMismatchException e) {
                System.out.println("⚠️ Ingrese un número válido.");
                sc.nextLine(); // limpiar entrada errónea
            }

        } while (opcion != 0);

        sc.close();
    }

    // --- MÉTODOS CRUD ---

    // ➕ CREAR
    public static void agregarObra(Scanner sc, ObraServicio servicio) {
        try {
            System.out.println("\n--- Agregar nueva obra ---");
            System.out.print("ID (número): ");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.print("Título: ");
            String titulo = sc.nextLine();

            System.out.print("Autor: ");
            String autor = sc.nextLine();

            System.out.print("Año (número): ");
            int anio = sc.nextInt();
            sc.nextLine();

            System.out.print("Técnica: ");
            String tecnica = sc.nextLine();

            Obra nueva = new Obra(id, titulo, autor, anio, tecnica);
            servicio.agregarObra(nueva);

        } catch (InputMismatchException e) {
            System.out.println("❌ Error: año o ID deben ser números enteros.");
            sc.nextLine(); // limpiar buffer
        }
    }

    // ✏️ EDITAR
    public static void editarObra(Scanner sc, ObraServicio servicio) {
        try {
            System.out.println("\n--- Editar obra ---");
            System.out.print("ID de la obra a editar: ");
            int idEditar = sc.nextInt();
            sc.nextLine();

            System.out.print("Nuevo título: ");
            String nuevoTitulo = sc.nextLine();

            System.out.print("Nuevo autor: ");
            String nuevoAutor = sc.nextLine();

            System.out.print("Nuevo año: ");
            int nuevoAnio = sc.nextInt();
            sc.nextLine();

            System.out.print("Nueva técnica: ");
            String nuevaTecnica = sc.nextLine();

            Obra obraEditada = new Obra(idEditar, nuevoTitulo, nuevoAutor, nuevoAnio, nuevaTecnica);
            servicio.editarObra(idEditar, obraEditada);

        } catch (InputMismatchException e) {
            System.out.println("⚠️ Ingrese valores válidos.");
            sc.nextLine();
        }
    }

    // 🗑️ ELIMINAR
    public static void eliminarObra(Scanner sc, ObraServicio servicio) {
        try {
            System.out.println("\n--- Eliminar obra ---");
            System.out.print("ID de la obra a eliminar: ");
            int idEliminar = sc.nextInt();
            sc.nextLine();

            servicio.eliminarObra(idEliminar);

        } catch (InputMismatchException e) {
            System.out.println("⚠️ ID inválido.");
            sc.nextLine();
        }
    */}
}

