package com.productos.app.model.productos;

public class Comestible extends Producto {
    public String getPresentacion() {
        return presentacion;
    }

    private String presentacion;

    public Comestible(String codigo, String descripcion, double precioBase, int stock, String presentacion) {
        // 'super' llama al constructor de Producto para asignar ID, codigo, etc.
        super(TipoProducto.COMESTIBLE,codigo, descripcion, precioBase,stock);
        this.presentacion= presentacion;
    }

    public Comestible(String codigo, String descripcion, double precioBase, int stock,int anulado, String presentacion) {

        super(TipoProducto.COMESTIBLE,codigo, descripcion, precioBase,stock,anulado);
        this.presentacion= presentacion;
    }





    @Override
    public double calcularPrecioFinal() {
        // Por ejemplo, los libros tienen un impuesto menor (solo el 10%)
        return this.precioBase * 1.21;
    }

    @Override
    public void mostrarInfo() {
        super.mostrarInfo(); // Imprime el ID, Cod, Stock y Base
        System.out.println("│    Presentación: " + presentacion);
        System.out.printf("│    PRECIO FINAL: $%.2f%n", calcularPrecioFinal());
        System.out.println("└────────────────────────────────────────────");
    }





}
