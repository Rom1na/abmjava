package com.productos.app.model.ventas;

import com.productos.app.model.productos.Producto;

public class ItemPedido {


    private Producto producto;
    private int cantidad;



    public Producto getProducto() {
        return producto;
    }


    public int getCantidad() {
        return cantidad;
    }



    public ItemPedido(Producto producto,int cantidad){
        this.producto = producto;
        this.cantidad = cantidad;
    }

    public double getSubtotal(){
        return producto.getPrecioBase() * cantidad;
    }


    public void mostrarRenglon() {
        // Un solo %n al final para que todo salga en un solo renglón
        System.out.printf("%-20s x%-3d | Precio unitario : $%.2f | Subtotal: $%.2f%n",
                producto.getDescripcion(),
                cantidad,
                producto.getPrecioBase(),
                getSubtotal());
    }

    public String toCSV (int idPedido){
        return idPedido + ","+ producto.getCodigo() + ","+ cantidad;

    }









}
