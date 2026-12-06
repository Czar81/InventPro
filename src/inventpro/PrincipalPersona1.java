package inventpro;

import java.util.Scanner;

/**
 * Main temporal de Persona 1 para probar el ArbolBST por consola
 * antes de integrarlo con el menu principal.
 */
public class PrincipalPersona1 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArbolBST arbol = new ArbolBST();
        String op = "";

        do {
            System.out.println("\n--- PERSONA 1 - ARBOL BST ---");
            System.out.println("a) Registrar producto");
            System.out.println("b) Buscar producto");
            System.out.println("c) Modificar producto");
            System.out.println("g) Ver arbol / Recorridos");
            System.out.println("0) Salir");
            System.out.print("Opcion: ");
            op = sc.nextLine().trim().toLowerCase();

            switch (op) {
                case "a":
                    if (arbol.insertar(leerProducto(sc, "Codigo: "))) {
                        System.out.println("Producto registrado.");
                    } else {
                        System.out.println("Error: codigo duplicado.");
                    }
                    break;
                case "b":
                    System.out.print("Codigo a buscar: ");
                    Producto p = arbol.buscar(sc.nextLine().trim());
                    if (p != null) {
                        System.out.println(p);
                    } else {
                        System.out.println("No encontrado.");
                    }
                    break;
                case "c":
                    if (arbol.modificar(leerProducto(sc, "Codigo a modificar: "))) {
                        System.out.println("Modificado.");
                    } else {
                        System.out.println("No encontrado.");
                    }
                    break;
                case "g":
                    System.out.println("\n-- Inorden (ordenado por codigo) --");
                    System.out.print(arbol.inorden());
                    System.out.println("\n-- Preorden --");
                    System.out.print(arbol.preorden());
                    System.out.println("\n-- Postorden --");
                    System.out.print(arbol.postorden());
                    System.out.println("\nValor total del inventario: " + arbol.calcularValorTotal());
                    break;
                case "0":
                    System.out.println("Saliendo...");
                    break;
                default:
                    System.out.println("Opcion incorrecta.");
                    break;
            }
        } while (!op.equals("0"));
        sc.close();
    }

    private static Producto leerProducto(Scanner sc, String mensajeCodigo) {
        Producto p = new Producto();
        System.out.print(mensajeCodigo);
        p.setCodigo(sc.nextLine().trim());
        System.out.print("Nombre: ");
        p.setNombre(sc.nextLine());
        System.out.print("Categoria: ");
        p.setCategoria(sc.nextLine());
        System.out.print("Precio: ");
        p.setPrecio(Double.parseDouble(sc.nextLine()));
        System.out.print("Cantidad: ");
        p.setCantidad(Integer.parseInt(sc.nextLine()));
        System.out.print("Stock minimo: ");
        p.setStockMinimo(Integer.parseInt(sc.nextLine()));
        return p;
    }
}
