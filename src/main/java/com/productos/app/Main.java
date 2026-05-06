package com.productos.app;
import  com.productos.app.utils.Consola;
import com.productos.app.utils.Menu;
import com.productos.app.services.Manager;


public class Main {

    public static void main(String[] args) {
        boolean continuar = true;
        Manager.cargarCSV();
        Manager.cargarVentasCSV();

        while (continuar){


              int opcion = Menu.mostrarPrincipal();

            switch (opcion) {
                case 1:
                    System.out.println("-> Alta de producto");
                    Manager.crearProducto();
                    Consola.esperarEnter();
                    break;

                case 2:
                    System.out.println("->Ingreso de pedido..");
                    Manager.ingresarPedido();
                    Consola.esperarEnter();
                    break;

                case 3:
                    System.out.println("Modificación de Producto");
                    Manager.modificarProducto();
                    break;

                case  4:
                    System.out.println("Eliminación de Producto");
                    Manager.eliminarProducto();
                    Consola.esperarEnter();
                    break;

                case 5:
                    System.out.println("-> Listando productos...");
                    Manager.mostrarInventario();
                    Consola.esperarEnter();
                    break;

                case 6:
                    System.out.println("-> Listando pedidos...");
                    Manager.mostrarVentasDelDia();
                    Consola.esperarEnter();
                    break;

                case 7:
                    System.out.println("Gestion de Stock");
                    Manager.gestionarStock();
                    break;

                case 8:
                    System.out.println("Saliendo del sistema.... - off - ");
                    Manager.guardarCSV();
                    Manager.guardarVentas();
                    continuar = false;
                    break;




                default:
                    System.out.println("❌ Opción no válida, intentá de nuevo.");


            }






        }






    }

}
