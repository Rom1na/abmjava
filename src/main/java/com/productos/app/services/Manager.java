package com.productos.app.services;

import com.productos.app.model.productos.*;
import com.productos.app.model.ventas.Pedido;
import com.productos.app.model.ventas.ItemPedido;
import com.productos.app.utils.*;

import java.io.*;
import java.util.ArrayList;
import java.util.List;


public class Manager {

    // el inventario de productos 'vive' sólo en la clase manager
    private static final List<Producto> inventario = new ArrayList<>();
    private static List<Pedido> listaPedidos = new ArrayList<>();

    public static void crearProducto() {
        // 1. Se consulta qué tipo de producto es
        TipoProducto tipo = Menu.elegirTipoDinamico();

        // 2. Se piden os datos comunes (de la madre)
        String cod = Consola.leerTexto("Código");
        String desc = Consola.leerTexto("Descripción");
        double precio = Consola.leerDouble("Precio Base");
        int stock = Consola.leerInt("Stock");

        // 3. Según el tipo, se pide  lo específico y se crea el objeto
        switch (tipo) {
            case LIBRO:
                String autor = Consola.leerTexto("Autor");
                inventario.add(new Libro(cod, desc, precio, stock,autor));
                break;

            case COMESTIBLE:
                String presentacion = Consola.leerTexto("Presentación");
                inventario.add(new Comestible(cod,desc,precio,stock,presentacion));
                break;

            case INDUMENTARIA:
                String talle = Consola.leerTexto("Talle");
                inventario.add(new Indumentaria(cod,desc,precio,stock,talle));
                break;


            // ... resto de casos
        }
        System.out.println("✅ Producto guardado en el inventario.");
    }

    public static void mostrarInventario() {
        if (inventario.isEmpty()) {
            System.out.println("El inventario está vacío.");
        } else {
            for (Producto p : inventario) {
                if(p.isAnulado()==0) {
                    p.mostrarInfo();
                }
            }
        }
    }


    public static void ingresarPedido() {
        Pedido nuevoPedido = new Pedido();
        boolean finalizado = false;

        System.out.println("\n========================================");
        System.out.println("       NUEVA VENTA - GESTIONADOR       ");
        System.out.println("========================================");

        while (!finalizado) {
            System.out.println("\n[1] Código directo | [2] Buscar por nombre | [3] Finalizar y cobrar | [0] Cancelar");
            int opcion = (int) Consola.leerDouble("Seleccione una opción");

            Producto productoSeleccionado = null;

            switch (opcion) {
                case 1:
                    String cod = Consola.leerTexto("Ingrese el código del producto");
                    productoSeleccionado = buscarPorCodigo(cod);
                    break;

                case 2:
                    productoSeleccionado = buscadorInteractivoPorNombre();
                    break;

                case 3:
                    if (!nuevoPedido.getItems().isEmpty()) {

                        nuevoPedido.mostrarTicket();
                        finalizado = true;
                    } else {
                        System.out.println("⚠️ No podés finalizar un pedido sin productos. Elegí 'Cancelar' para salir.");
                    }
                    break;

                case 0:
                    System.out.println("⚠️ Pedido cancelado.");
                    return; // Salimos del método sin guardar nada

                default:
                    System.out.println("❌ Opción no válida.");
                    continue;
            }

            // Si encontramos un producto (ya sea por código o nombre)
            if (productoSeleccionado != null) {
                int cant = Consola.leerInt("Cantidad de '" + productoSeleccionado.getDescripcion() + "'");

                if (cant > 0) {
                    ItemPedido nuevoItem = new ItemPedido(productoSeleccionado, cant);
                    nuevoPedido.agregarItem(nuevoItem);
                    productoSeleccionado.restarStock(cant);
                    System.out.println("✅ Añadido al carrito.");
                } else {
                    System.out.println("❌ La cantidad debe ser mayor a 0.");
                }
            } else if (opcion != 3) {
                System.out.println("❌ Producto no encontrado.");
            }
        }

        // Al salir del bucle, si tiene items, lo guarda.
        if (!nuevoPedido.getItems().isEmpty()) {
            listaPedidos.add(nuevoPedido);
            nuevoPedido.mostrarTicket();
            System.out.println("\n✔ Venta registrada exitosamente.");
        } else {
            System.out.println("⚠️ No se registraron productos, el pedido no se guardó.");
        }
    }


    public static Producto buscarPorCodigo(String codigo) {
        for (Producto p : inventario) {
            if (p.getCodigo().equalsIgnoreCase(codigo)) {
                return p; //  Producto encontrado, devuelve el objeto completo
            }
        }
        return null; // Si termina el bucle y no lo vio, devuelve null
    }






    private static Producto buscadorInteractivoPorNombre() {
        String busqueda = Consola.leerTexto("Escriba el nombre o parte de él");
        List<Producto> coincidencias = new ArrayList<>();

        // Buscamos en nuestro catálogo (inventario)
        for (Producto p : inventario) {
            if (p.getDescripcion().toLowerCase().contains(busqueda.toLowerCase())) {
                coincidencias.add(p);
            }
        }

        if (coincidencias.isEmpty()) {
            return null;
        }

        // Si hay una sola coincidencia, la devuelve directo
        if (coincidencias.size() == 1) {
            System.out.println("✨ Encontrado: " + coincidencias.get(0).getDescripcion());
            return coincidencias.get(0);
        }

        // Si hay varias, el usuario elige
        System.out.println("\nSe encontraron varias opciones:");
        for (int i = 0; i < coincidencias.size(); i++) {
            System.out.println((i + 1) + ". " + coincidencias.get(i).getDescripcion() + " ($" + coincidencias.get(i).getPrecioBase() + ")");
        }

        int sel = (int) Consola.leerDouble("Seleccione el número (o 0 para cancelar)") - 1;

        if (sel >= 0 && sel < coincidencias.size()) {
            return coincidencias.get(sel);
        }

        return null;
    }

    public static void gestionarStock() {
        System.out.println("\n--- GESTIÓN DE INVENTARIO ---");
        Producto p = buscadorInteractivoPorNombre(); // Reutiliza buscador

        if (p != null) {
            System.out.println("Producto: " + p.getDescripcion());
            System.out.println("Stock actual: " + p.getStock());

            System.out.println("\n[1] Cargar entrada (Sumar) | [2] Ajuste manual (Sobreescribir) | [0] Volver");
            int subOpcion = Consola.leerInt("Seleccione una opción");

            switch (subOpcion) {
                case 1 -> {
                    int cantidad = Consola.leerInt("Cantidad a ingresar");
                    if (cantidad > 0) {
                        p.sumarStock(cantidad);
                        System.out.println("✅ Stock actualizado con éxito.");
                    }
                }
                case 2 -> {
                    int nuevoStock = Consola.leerInt("Ingrese el stock real actual");
                    if (nuevoStock >= 0) {
                        p.setStock(nuevoStock);
                        System.out.println("✅ Stock ajustado correctamente.");
                    }
                }
                case 0 -> System.out.println("Saliendo de gestión...");
                default -> System.out.println("Opción no válida.");
            }
        } else {
            System.out.println("❌ No se encontró el producto.");
        }
    }










    public static void mostrarVentasDelDia() {
        if (listaPedidos.isEmpty()) {
            System.out.println("No hay ventas registradas.");
        } else {
            for (Pedido p : listaPedidos) {
                p.mostrarTicket(); // Reutiliza el método creado en la clase Pedido
            }
        }
    }






    public static void guardarCSV() {
        String ruta = "productos.csv";
        try (PrintWriter writer = new PrintWriter(new FileWriter(ruta))) {
            for (Producto p : inventario) {
                // Crea la línea base con los datos comunes
                StringBuilder linea = new StringBuilder();
                linea.append(p.getTipo()).append(",")
                        .append(p.getCodigo()).append(",")
                        .append(p.getDescripcion()).append(",")
                        .append(p.getPrecioBase()).append(",")
                        .append(p.getStock()).append(",")
                        .append(p.isAnulado());

                // Si es un Libro, agrega su dato específico y asi con los tipos
                if (p instanceof Libro) {
                    linea.append(",").append(((Libro) p).getAutor());
                }
                if (p instanceof Comestible) {
                    linea.append(",").append(((Comestible) p).getPresentacion());
                }
                if (p instanceof Indumentaria) {
                    linea.append(",").append(((Indumentaria) p).getTalle());
                }


                writer.println(linea.toString());
            }
            System.out.println("💾 Datos guardados en " + ruta);
        } catch (IOException e) {
            System.out.println("❌ Error al guardar: " + e.getMessage());
        }
    }

    public static void guardarVentas(){
        String pathPedidos = "pedidos.csv";
        String pathItems = "items_pedidos.csv";

        try(PrintWriter pwPedidos = new PrintWriter(new FileWriter(pathPedidos));
        PrintWriter pwItems = new PrintWriter(new FileWriter(pathItems))){

            for (Pedido p : listaPedidos){
                pwPedidos.println(p.toCSV());

                for(ItemPedido item: p.getItems()){
                    pwItems.println(item.toCSV(p.getIdPedido()));

                }

            }
            System.out.println("💾 Ventas e ítems guardados correctamente.");

        }catch (IOException e){
            System.out.println("❌ Error al persistir ventas: " + e.getMessage());
        }



    }

    public static void cargarCSV() {
        String ruta = "productos.csv";
        File archivo = new File(ruta);

        if (!archivo.exists()) return; // Si no hay archivo, no hace nada

        try (BufferedReader reader = new BufferedReader(new FileReader(archivo))) {
            String linea;
            inventario.clear(); // Limpia para no duplicar

            while ((linea = reader.readLine()) != null) {




                String[] datos = linea.split(",");



                TipoProducto tipo = TipoProducto.valueOf(datos[0]); // Convierte texto a Enum

                String cod = datos[1];
                String desc = datos[2];
                double precio = Double.parseDouble(datos[3]);
                int stock = Integer.parseInt(datos[4]);
                int anulado = Integer.parseInt(datos[5]);

                switch (tipo) {
                    case LIBRO:
                        String autor = datos[6];
                        inventario.add(new Libro(cod, desc, precio, stock, anulado,autor));
                        break;
                    case COMESTIBLE:
                        String presentacion= datos[6];
                        inventario.add(new Comestible(cod,desc,precio, stock,anulado,presentacion));
                        break;
                    case INDUMENTARIA:
                        String talle = datos[6];
                        inventario.add(new Indumentaria(cod,desc,precio, stock,anulado, talle));
                        break;


                    // ... los otros tipos
                }
            }
            System.out.println("📦 " + inventario.size() + " productos cargados desde el archivo.");
        } catch (IOException e) {
            System.out.println("❌ Error al cargar: " + e.getMessage());
        }
    }

    public static void modificarProducto() {
        System.out.println("\n--- MODIFICAR DATOS DE PRODUCTO ---");
        Producto p = buscadorInteractivoPorNombre();

        if (p != null) {
            System.out.println("Editando: " + p.getDescripcion() + " (Código: " + p.getCodigo() + ")");
            System.out.println("------------------------------------------");

            // 1. Modificar Descripción
            System.out.println("Descripción actual: " + p.getDescripcion());
            String nuevaDesc = Consola.leerTexto("Nueva descripción (o Enter para mantener)");

            if (!nuevaDesc.trim().isEmpty()) {
                p.setDescripcion(nuevaDesc);
            }

            // 2. Modificar Precio
            System.out.println("Precio actual: $" + p.getPrecioBase());
            System.out.println("Ingrese nuevo precio (o -1 para mantener): ");
            double nuevoPrecio = Consola.leerDouble(""); // Usamos tu leerDouble

            if (nuevoPrecio >= 0) {
                p.setPrecioBase(nuevoPrecio);
            }

            System.out.println("\n✅ Producto actualizado exitosamente.");
            System.out.println("Resumen: " + p.getDescripcion() + " | $" + p.getPrecioBase());

        } else {
            System.out.println("❌ Operación cancelada o producto no encontrado.");
        }
    }

    public static void eliminarProducto() {
        System.out.println("\n--- BORRAR PRODUCTO ---");
        Producto p = buscadorInteractivoPorNombre();

        if (p != null) {
            System.out.println("Producto seleccionado: " + p.getDescripcion() + " (Código: " + p.getCodigo() + ")");
            System.out.println("------------------------------------------");

            String respuesta = "";
            // Bucle de validación: No sale hasta que sea S o N
            while (true) {
                respuesta = Consola.leerTexto("¿Confirma Eliminación? S/N").trim().toUpperCase();

                if (respuesta.equals("S") || respuesta.equals("N")) {
                    break; // Entrada válida, rompemos el bucle
                }
                System.out.println("⚠️ Entrada no válida. Por favor, ingresá S o N.");
            }

            if (respuesta.equals("S")) {
                p.setAnulado(1); // El 1 representa el borrado lógico
                System.out.println("\n✅ Producto eliminado exitosamente.");
                System.out.println("Resumen: " + p.getDescripcion() + " | Estado: ANULADO");
            } else {
                System.out.println("\n❌ Operación cancelada por el usuario.");
            }

        } else {
            System.out.println("❌ Operación cancelada o producto no encontrado.");
        }
    }





    public static void cargarVentasCSV() {
        // 1. Cargar las Cabeceras (pedidos.csv)
        File filePedidos = new File("pedidos.csv");
        if (filePedidos.exists()) {
            try (BufferedReader br = new BufferedReader(new FileReader(filePedidos))) {
                String linea;
                while ((linea = br.readLine()) != null) {
                    if (linea.trim().isEmpty()) continue;
                    String[] datos = linea.split(",");

                    // Reconstruimos el pedido (necesitás un constructor que acepte ID y Fecha)
                    int id = Integer.parseInt(datos[0]);
                    // Para simplificar, podés crear el pedido y asignarle el ID
                    Pedido p = new Pedido(id, datos[1]);
                    listaPedidos.add(p);
                }
            } catch (IOException e) {
                System.out.println("Error al cargar cabeceras: " + e.getMessage());
            }
        }

        // 2. Cargar los Detalles (items_pedidos.csv) y vincularlos
        File fileItems = new File("items_pedidos.csv");
        if (fileItems.exists()) {
            try (BufferedReader br = new BufferedReader(new FileReader(fileItems))) {
                String linea;
                while ((linea = br.readLine()) != null) {
                    if (linea.trim().isEmpty()) continue;
                    String[] datos = linea.split(",");

                    int idPedido = Integer.parseInt(datos[0]);
                    String codProd = datos[1];
                    int cant = Integer.parseInt(datos[2]);

                    // BUSCA el pedido y el producto en las listas que ya tiene en memoria
                    Pedido pedEncontrado = buscarPedidoPorId(idPedido);
                    Producto prodEncontrado = buscarPorCodigo(codProd);

                    if (pedEncontrado != null && prodEncontrado != null) {
                        ItemPedido item = new ItemPedido(prodEncontrado, cant);
                        pedEncontrado.agregarItem(item);
                    }
                }
            } catch (IOException e) {
                System.out.println("Error al cargar items: " + e.getMessage());
            }
        }
    }


    private static Pedido buscarPedidoPorId(int id) {
        for (Pedido p : listaPedidos) {
            if (p.getIdPedido() == id) return p;
        }
        return null;
    }








}
