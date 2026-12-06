package inventpro;

import java.util.Scanner;

public class PrincipalPersona1 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArbolBST arbol = new ArbolBST();
        int opcion;

        do {
            System.out.println("\n--- PERSONA 1 - ARBOL BST ---");
            System.out.println("a) Registrar producto");
            System.out.println("b) Buscar producto");
            System.out.println("c) Modificar producto");
            System.out.println("g) Ver arbol / Recorridos");
            System.out.println("0) Salir");
            System.out.print("Opcion: ");
            String op = sc.nextLine().toLowerCase();
            opcion = op.equals("0") ? 0 : op.charAt(0);

            switch (op) {
                case "a":
                    System.out.print("Codigo: ");
                    int codigo = Integer.parseInt(sc.nextLine());
                    System.out.print("Nombre: ");
                    String nombre = sc.nextLine();
                    System.out.print("Precio: ");
                    double precio = Double.parseDouble(sc.nextLine());
                    System.out.print("Cantidad: ");
                    int cantidad = Integer.parseInt(sc.nextLine());
                    if (arbol.insertar(new Producto(codigo, nombre, precio, cantidad))) {
                        System.out.println("Producto registrado.");
                    } else {
                        System.out.println("Error: codigo duplicado.");
                    }
                    break;
                case "b":
                    System.out.print("Codigo a buscar: ");
                    int codB = Integer.parseInt(sc.nextLine());
                    Producto p = arbol.buscar(codB);
                    if (p != null) System.out.println(p);
                    else System.out.println("No encontrado.");
                    break;
                case "c":
                    System.out.print("Codigo a modificar: ");
                    int codM = Integer.parseInt(sc.nextLine());
                    System.out.print("Nuevo nombre: ");
                    String nNom = sc.nextLine();
                    System.out.print("Nuevo precio: ");
                    double nPre = Double.parseDouble(sc.nextLine());
                    System.out.print("Nueva cantidad: ");
                    int nCant = Integer.parseInt(sc.nextLine());
                    if (arbol.modificar(codM, nNom, nPre, nCant)) {
                        System.out.println("Modificado.");
                    } else {
                        System.out.println("No encontrado.");
                    }
                    break;
                case "g":
                    System.out.println("\n-- Inorden (ordenado por codigo) --");
                    arbol.inorden();
                    System.out.println("\n-- Preorden --");
                    arbol.preorden();
                    System.out.println("\n-- Postorden --");
                    arbol.postorden();
                    System.out.println("\nValor total del inventario: " + arbol.calcularValorTotal());
                    break;
                case "0":
                    System.out.println("Saliendo...");
                    break;
                default:
                    System.out.println("Opcion incorrecta.");
                    break;
            }
        } while (opcion != 0);
        sc.close();
    }
}
