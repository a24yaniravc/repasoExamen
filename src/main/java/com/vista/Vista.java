package com.vista;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import com.controlador.ControladorBD;
import com.modelo.Producto;

public class Vista {
    Scanner scanner = new Scanner(System.in);

    public void menu() {
        boolean menuActivo = true;
        String respuesta = "";

        while (menuActivo) {
            System.out.println("");
            System.out.println("==== Menú ====");
            System.out.println("1. Crear producto");
            System.out.println("2. Listar productos");
            System.out.println("3. Crear pedido");
            System.out.println("4. Ver pedido");
            System.out.println("5. Eliminar pedido");
            System.out.println("6. Salir");

            System.out.print("¿Qué desea hacer? ");
            respuesta = scanner.nextLine();

            switch (respuesta) {
                case "1":
                    System.out.println("> Creando producto");
                    System.out.print("Nombre: ");
                    String nombre = scanner.nextLine();
                    System.out.print("Precio: ");
                    double precio = scanner.nextDouble();
                    System.out.print("Stock: ");
                    int stock = scanner.nextInt();

                    ControladorBD.getGestorProducto().insertarProducto(nombre, precio, stock);
                    scanner.nextLine();
                    break;
                case "2":
                    System.out.println("> Listando productos");
                    System.out.println("");
                    System.out.println("==== Productos ====");
                    ControladorBD.getGestorProducto().selectTodosProductos();
                    break;
                case "3":
                    System.out.println("> Creando pedido");
                    System.out.print("Fecha: ");
                    String fechaPedido = scanner.nextLine();
                    System.out.print("Total: ");
                    Double total = scanner.nextDouble();
                    scanner.nextLine();

                    System.out.println("");
                    System.out.println("=== Productos disponibles ===");
                    ControladorBD.getGestorProducto().selectTodosProductos();

                    int id = 0;
                    List<Producto> productos = new ArrayList<>();

                    while (id != -1) {
                        System.out.print("Elija por id. Para salir, escriba -1: ");
                        id = scanner.nextInt();
                        System.out.println("ID introducida: " + id);

                        if (id == -1) {
                            break;
                        }

                        Producto p = ControladorBD.getGestorProducto().selectProducto(id);

                        if (p != null) {
                            productos.add(p);
                            System.out.println("¡Producto con ID " + id + " seleccionado!");
                        } else {
                            System.out.println("¡Esa ID no es válida!");
                        }
                    }

                    ControladorBD.getGestorPedido().insertarPedido(fechaPedido, total, productos);
                    scanner.nextLine();
                    break;
                case "4":
                    System.out.println("> Ver pedido");
                    System.out.println("");
                    System.out.print("ID: ");
                    int idPedido = scanner.nextInt();

                    ControladorBD.getGestorPedido().selectPedido(idPedido);
                    scanner.nextLine();
                    break;
                case "5":
                    System.out.println("> Eliminar pedido");
                    System.out.println("");
                    System.out.print("ID: ");
                    int idP = scanner.nextInt();

                    ControladorBD.getGestorPedido().borrarPedido(idP);
                    scanner.nextLine();
                    break;
                case "6":
                    System.out.println("Saliendo...");
                    menuActivo = false;
                    break;
                default:
                    System.out.println("Seleccione un valor correcto.");
                    break;
            }
        }
    }
}
