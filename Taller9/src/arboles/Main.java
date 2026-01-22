package arboles;

import java.io.File;
import java.net.URL;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        BinaryTree tree = new BinaryTree();

        while (true) {

            // ===== MENÚ 1: SELECCIÓN DE ARCHIVO =====
            String selectedFile = seleccionarArchivo(sc);
            if (selectedFile == null) {
                System.out.println("No hay archivos .txt en la carpeta data.");
                break;
            }

            try {
                tree = new BinaryTree(); // reiniciar árbol
                tree.loadFromFile("data/" + selectedFile);
            } catch (Exception e) {
                System.out.println("Error al cargar el archivo: " + e.getMessage());
                continue;
            }

            // ===== MENÚ 2: RECORRIDOS =====
            int opcion;
            do {
                System.out.println("\n===== MENÚ DE RECORRIDOS =====");
                System.out.println("1. Preorden");
                System.out.println("2. Inorden");
                System.out.println("3. Postorden");
                System.out.println("4. Por niveles");
                System.out.println("5. Seleccionar txt");
                System.out.println("0. Salir");
                System.out.print("Seleccione una opción: ");

                opcion = sc.nextInt();
                System.out.println();

                switch (opcion) {
                    case 1:
                        System.out.println("Recorrido Preorden:");
                        tree.preorden(tree.root);
                        break;

                    case 2:
                        System.out.println("Recorrido Inorden:");
                        tree.inorden(tree.root);
                        break;

                    case 3:
                        System.out.println("Recorrido Postorden:");
                        tree.postorden(tree.root);
                        break;

                    case 4:
                        System.out.println("Recorrido Por Niveles:");
                        tree.porNiveles();
                        break;

                    case 5:
                        System.out.println("Volviendo al menú de archivos...");
                        break;

                    case 0:
                        System.out.println("Saliendo del programa...");
                        sc.close();
                        return;

                    default:
                        System.out.println("Opción inválida");
                }

                System.out.println();

            } while (opcion != 5);
        }
    }

    // ===== MÉTODO PARA LISTAR Y SELECCIONAR TXT =====
    private static String seleccionarArchivo(Scanner sc) {

        try {
            URL url = Main.class.getClassLoader().getResource("data");
            if (url == null) return null;

            File folder = new File(url.toURI());
            File[] files = folder.listFiles((dir, name) -> name.endsWith(".txt"));

            if (files == null || files.length == 0) return null;

            System.out.println("\n===== ARCHIVOS DISPONIBLES =====");
            for (int i = 0; i < files.length; i++) {
                System.out.println((i + 1) + ". " + files[i].getName());
            }
            System.out.print("Seleccione un archivo: ");

            int opcion = sc.nextInt();

            if (opcion < 1 || opcion > files.length) {
                System.out.println("Selección inválida");
                return null;
            }

            return files[opcion - 1].getName();

        } catch (Exception e) {
            System.out.println("Error al leer la carpeta data");
            return null;
        }
    }
}
