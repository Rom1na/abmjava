package com.productos.app.utils;
import com.productos.app.model.productos.TipoProducto;

public class Menu {

    public static int mostrarPrincipal() {
        System.out.println("\n" + "=".repeat(40));
        System.out.println("ADMISTRACION DE VENTAS");
        System.out.println("=".repeat(40));
        System.out.println("1. Cargar nuevo Producto");
        System.out.println("2. Cargar Pedido ");
        System.out.println("3. Modificar Producto");
        System.out.println("4. Elminar Producto");
        System.out.println("5. Listar Productos");
        System.out.println("6. Listar Pedidos");
        System.out.println("7. Gestor de stock");
        System.out.println("8. Salir");
        System.out.println("=".repeat(40));

        return (int) Consola.leerDouble("Elija una opcion");

    }

    public static TipoProducto elegirTipoDinamico() {
        TipoProducto[] tipos = TipoProducto.values(); // Trae un array con todos los valores

        for (int i = 0; i < tipos.length; i++) {
            System.out.println((i + 1) + ". " + tipos[i]);
        }

        int seleccion = (int) Consola.leerDouble("Seleccione tipo") - 1;

        // Valida que esté en el rango
        if (seleccion >= 0 && seleccion < tipos.length) {
            return tipos[seleccion];
        }
        return tipos[0]; // Por defecto el primero
    }



}
