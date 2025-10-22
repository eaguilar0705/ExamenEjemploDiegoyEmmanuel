package test;

import model.Publicacion;
import service.DAOPublicacion;

import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        DAOPublicacion dao = new DAOPublicacion();

        int opcion;
        do {
            System.out.println("1. Agregar publicación");
            System.out.println("2. Listar publicaciones");
            System.out.println("3. Buscar publicación por ID");
            System.out.println("4. Actualizar publicación");
            System.out.println("5. Eliminar publicación");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opción: ");
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1 -> {
                    System.out.print("Nombre: ");
                    String nombre = sc.nextLine();
                    System.out.print("Descripción: ");
                    String descripcion = sc.nextLine();
                    System.out.print("Fecha (YYYY-MM-DD): ");
                    LocalDate fecha = LocalDate.parse(sc.nextLine());

                    Publicacion p = new Publicacion(nombre, descripcion, fecha);
                    dao.guardar(p);
                }

                case 2 -> {
                    List<Publicacion> lista = dao.listarTodas();
                    lista.forEach(System.out::println);
                }

                case 3 -> {
                    System.out.print("Ingrese ID: ");
                    String id = sc.nextLine();
                    Publicacion p = dao.buscarPorId(id);
                    System.out.println(p != null ? p : "No encontrada");
                }

                case 4 -> {
                    System.out.print("ID de publicación a actualizar: ");
                    String id = sc.nextLine();
                    Publicacion p = dao.buscarPorId(id);
                    if (p != null) {
                        System.out.print("Nuevo nombre: ");
                        p.setNombrePublicacion(sc.nextLine());
                        System.out.print("Nueva descripción: ");
                        p.setDescripcionPublicacion(sc.nextLine());
                        System.out.print("Nueva fecha (YYYY-MM-DD): ");
                        p.setFechaPublicacion(LocalDate.parse(sc.nextLine()));
                        dao.actualizar(p);
                    } else {
                        System.out.println("No existe publicación con ese ID");
                    }
                }

                case 5 -> {
                    System.out.print("ID a eliminar: ");
                    String id = sc.nextLine();
                    dao.eliminar(id);
                }

                case 0 -> System.out.println("Saliendo...");
                default -> System.out.println("Opción inválida.");
            }
        } while (opcion != 0);

        sc.close();
    }
}
