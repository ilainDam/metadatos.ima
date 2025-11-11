package org.example;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.Scanner;

public class Menu {

    public static void menu() throws SQLException {
        Scanner leer = new Scanner(System.in);
        int opcion;
        do {
            System.out.println("-- MENU PRINCIPAL --");
            System.out.println("1. Gestor Migración");
            System.out.println("2. Gestor BBDD");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opción: ");
            opcion = leer.nextInt();

            switch (opcion) {
                case 1 -> menuGestorMigracion();
                case 2 -> menuBBDD();
                case 0 -> {}
                default -> System.out.println("Opción no válida.");
            }
        } while (opcion != 0);
    }
    public static void menuGestorMigracion() throws SQLException {
        Connection conOriginal = ConexionOriginal.getConexionBD();
        Connection conDestino = ConexionDestino.getConexionBD();
        Scanner leer = new Scanner(System.in);
        int opcion;
        do {
                System.out.println("-- MENÚ DE MIGRACIÓN --");
                System.out.println("1. Crear tablas");
                System.out.println("2. Pasar datos");
                System.out.println("0. Volver");
                System.out.print("Seleccione una opción: ");
                opcion = leer.nextInt();

                switch (opcion) {
                    case 1 -> {
                        GestorMigracion.crearTablas(conOriginal, conDestino);
                    }
                    case 2 -> {
                        GestorMigracion.pasarDatos(conOriginal, conDestino);
                    }
                    case 0 ->{}
                    default -> System.out.println("Opción no válida.");
                }

            } while (opcion != 0);


    }
    public static void menuBBDD() throws SQLException {
        Scanner leer = new Scanner(System.in);
            int opcion;
            do {
                System.out.println("-- MENÚ GESTOR DE BBDD --");
                System.out.println("1. Insertar juego");
                System.out.println("2. Modificar juego");
                System.out.println("3. Mostrar juegos por compañía");
                System.out.println("0. Volver");
                System.out.print("Seleccione una opción: ");
                opcion = leer.nextInt();
                leer.nextLine();
                switch (opcion) {
                    case 1 -> {
                        Juego nuevo = pedirJuego();
                        GestorBBDD.insertarJuego(nuevo);
                    }
                    case 2 -> {
                        System.out.println("Introduce el ID del juego a modificar:");
                        int id = leer.nextInt();
                        leer.nextLine();
                        Juego modificado = pedirJuego();
                        GestorBBDD.modificarJuego(modificado,id);
                    }
                    case 3 -> GestorBBDD.juegosPorCompania();
                    case 0 ->{}
                    default -> System.out.println("Opción no válida.");
                }
            } while (opcion != 0);
    }
    public static Juego pedirJuego() {
        Scanner leer = new Scanner(System.in);
        System.out.println("\n--- Introduce los datos del juego ---");
        System.out.print("ID del juego: ");
        int id_game = leer.nextInt();
        leer.nextLine();
        System.out.print("Título: ");
        String title = leer.nextLine();
        System.out.print("Desarrollador: ");
        String developer = leer.nextLine();
        System.out.print("Publisher: ");
        String publisher = leer.nextLine();
        System.out.print("Europa: ");
        String europe_pal = leer.nextLine();
        System.out.print("Japón: ");
        String japan = leer.nextLine();
        System.out.print("Norteamérica: ");
        String north_america = leer.nextLine();
        return new Juego(id_game, title, developer, publisher, europe_pal, japan, north_america);
    }
}
