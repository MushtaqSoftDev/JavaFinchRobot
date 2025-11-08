/*
 * Maze.java        1.0 may 22, 2024
 *
 * Models the program.
 *
 * Copyright 2024 grupo de marlene,kevin,mushtaq,josue,alex <https://gitlab.inf.edt.cat/a212384kg/m03_projecte_robot>
 *
 * This is free software, licensed under the GNU General Public License v3.
 * See http://www.gnu.org/licenses/gpl.html for more information.
 */


package part2;
import java.util.*;
import java.sql.*;


/**
 * La clase Maze es una aplicación de consola que permite a los usuarios interactuar con un robot Finch a través de un menú.
 * Los usuarios pueden elegir entre ejecutar un laberinto predefinido o 
 * interactuar con un menú para realizar diversas operaciones como ejecutar órdenes, importar/exportar órdenes, y más.
 * 
 * @version 1.0 may 22, 2024
 */
public class Maze {

    /**
     * El punto de entrada del programa.
     * 
     * @param args Los argumentos de la línea de comandos (no se utilizan).
     * @throws ClassNotFoundException Si la clase de la base de datos no se encuentra.
     * @throws SQLException Si ocurre un error en la base de datos.
     */
    public static void main(String[] args) throws ClassNotFoundException, SQLException {
        int respuesta = 0;
        Scanner s = new Scanner(System.in);
        System.out.println("Deseas ver el menu(1) o hacer un laberinto(2)?");
        System.out.print(">>");
        respuesta = s.nextInt();
        if (respuesta == 1) {
            Menu();
        } else if (respuesta == 2) {
            executeLabyrinth();
        }
        s.close();
    }

    /**
     * Ejecuta un laberinto predefinido.
     * 
     * @throws ClassNotFoundException Si la clase de la base de datos no se encuentra.
     * @throws SQLException Si ocurre un error en la base de datos.
     */
    public static void executeLabyrinth() throws ClassNotFoundException, SQLException {
        int parte = 0;
        Scanner s = new Scanner(System.in);
        System.out.println("Escoge la parte A(1) o la B(2) del laberinto 2");
        System.out.print(">>");
        parte = s.nextInt();
        if (parte == 1) {
            FinchActionList fAction2 = new FinchActionList("laberinto2A");
            fAction2.connect();
            fAction2.importOrders();
            fAction2.displayOrders();
            fAction2.execute("1");
            fAction2.getFinch().quit();
        } else if (parte == 2) {
            FinchActionList fAction2B = new FinchActionList("laberinto2B");
            fAction2B.connect();
            fAction2B.importOrders();
            fAction2B.displayOrders();
            fAction2B.execute("1");
            fAction2B.getFinch().quit();
        } else {
            System.out.println("Laberinto erroneo");
        }
        s.close();
    }

    /**
     * Muestra un menú interactivo para realizar diversas operaciones con el robot Finch.
     * 
     * @throws ClassNotFoundException Si la clase de la base de datos no se encuentra.
     * @throws SQLException Si ocurre un error en la base de datos.
     */
    public static void Menu() throws ClassNotFoundException, SQLException {
        FinchActionList fa = new FinchActionList("laberint");
        int option = 0;
        boolean end = false;
        while (!end) {
            System.out.println("----------------------------------");
            System.out.println("1 Ejecutar una o varias órdenes");
            System.out.println("2 Importar las órdenes de un archivo");
            System.out.println("3 Exportar todas las órdenes a un archivo");
            System.out.println("4 Agregar una nueva orden");
            System.out.println("5 Borrar una orden");
            System.out.println("6 Ejecutar todas las órdenes");
            System.out.println("7 Borrar el archivo con las órdenes");
            System.out.println("8 Listar todas las órdenes en pantalla");
            System.out.println("9 Borrar todas las órdenes almacenadas");
            System.out.println("0 Salir");
            System.out.println("----------------------------------");

            Scanner s = new Scanner(System.in);
            System.out.print(">>");
            option = s.nextInt();

            switch (option) {
                case 1:
                    ejecutarOrdenes(fa, s);
                    break;
                case 2:
                    fa.importOrders();
                    System.out.println("Órdenes importadas correctamente");
                    break;
                case 3:
                    fa.exportOrders();
                    System.out.println("Órdenes exportadas correctamente");
                    break;
                case 4:
                    agregarOrden(fa, s);
                    break;
                case 5:
                    borrarOrden(fa, s);
                    break;
                case 6:
                    ejecutarTodasOrdenes(fa, s);
                    break;
                case 7:
                    fa.removeDataBaseTable();
                    System.out.println("Archivo eliminado correctamente");
                    break;
                case 8:
                    fa.displayOrders();
                    break;
                case 9:
                    fa.removeOrders();
                    System.out.println("Órdenes eliminadas correctamente");
                    break;
                case 0:
                    end = true;
                    s.close();
                    break;
            }
        }
    }

    /**
     * Ejecuta una o varias órdenes introducidas por el usuario.
     * 
     * @param fa El objeto FinchActionList que maneja las órdenes.
     * @param s El objeto Scanner para leer la entrada del usuario.
     */
    private static void ejecutarOrdenes(FinchActionList fa, Scanner s) {
        System.out.println("El formato de las órdenes es: ");
        System.out.println("\tMOVE <duration>(milisegundos) <left Velocity >(0-255) <right Velocity>(0-255)");
        System.out.println("\tNOSE <red>(0-255) <green>(0-255) <blue>(0-255)");
        String respuesta = "";
        System.out.print(">>");
        s.nextLine();
        while (!respuesta.equals("n")) {
            System.out.println("Introduce la orden que quieres ejecutar");
            System.out.print(">>");
            String order = s.nextLine();
            try {
                fa.executeOrder(order);
            } catch (Exception e) {
                System.out.println("Por favor introduce un formato de orden correcto");
                System.out.println("\tMOVE <duration>(milisegundos) <left Velocity >(0-255) <right Velocity>(0-255)");
                System.out.println("\tNOSE <red>(0-255) <green>(0-255) <blue>(0-255)");
            }
            System.out.println("Quieres ejecutar otra orden? (Y/N)");
            respuesta = s.nextLine().toLowerCase();
        }
    }

    /**
     * Agrega una nueva orden introducida por el usuario.
     * 
     * @param fa El objeto FinchActionList que maneja las órdenes.
     * @param s El objeto Scanner para leer la entrada del usuario.
     */
    private static void agregarOrden(FinchActionList fa, Scanner s) {
        String order = "";
        System.out.println("Introduce el orden deseada (formato)");
        System.out.println("\tMOVE <duration>(milisegundos) <left Velocity >(0-255) <right Velocity>(0-255)");
        System.out.println("\tNOSE <red>(0-255) <green>(0-255) <blue>(0-255)");
        order = s.nextLine();
        order = s.nextLine();
        String camps[] = order.split("\\s+");
        if (camps[0].equals("NOSE")) {
            FinchNose fNose = new FinchNose(order, fa.getFinch());
            fa.addAction(fNose);
            System.out.println("Orden añadida correctamente");
        } else if (camps[0].equals("MOVE")) {
            FinchMove fMove = new FinchMove(order, fa.getFinch());
            fa.addAction(fMove);
            System.out.println("Orden añadida correctamente");
        } else {
            System.out.println("Formato de orden incorrecto");
            System.out.println("\tMOVE <duration>(milisegundos) <left Velocity >(0-255) <right Velocity>(0-255)");
            System.out.println("\tNOSE <red>(0-255) <green>(0-255) <blue>(0-255)");
        }
    }

    /**
     * Borra una orden específica introducida por el usuario.
     * 
     * @param fa El objeto FinchActionList que maneja las órdenes.
     * @param s El objeto Scanner para leer la entrada del usuario.
     */
    private static void borrarOrden(FinchActionList fa, Scanner s) {
        s.nextLine();
        boolean correct = false;
        String remove = "";
        System.out.println("Introduce la orden a eliminar");
        remove = s.nextLine();
        for (FinchAction aux : fa.getActions()) {
            if (aux.getAction().equals(remove)) {
                fa.removeAction(aux);
                System.out.println("orden eliminada");
                correct = true;
            }
        }
        if (!correct) System.out.println("La orden no ha sido encontrada");
    }

    /**
     * Ejecuta todas las órdenes con un intervalo específico entre cada una.
     * 
     * @param fa El objeto FinchActionList que maneja las órdenes.
     * @param s El objeto Scanner para leer la entrada del usuario.
     */
    private static void ejecutarTodasOrdenes(FinchActionList fa, Scanner s) {
        String seconds = "";
        s.nextLine();
        System.out.println("Añade los segundos que desees entre cada acción");
        seconds = s.nextLine();
        fa.execute(seconds);
    }
}
