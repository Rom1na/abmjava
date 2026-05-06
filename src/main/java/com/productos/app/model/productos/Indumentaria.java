package com.productos.app.model.productos;

public class Indumentaria extends Producto {

    private String talle;

    public String getTalle() {
        return talle;
    }



    public Indumentaria(String codigo, String descripcion, double precioBase, int stock, String talle) {
        // 'super' llama al constructor de Producto para asignar ID, codigo, etc.
        super(TipoProducto.INDUMENTARIA,codigo, descripcion, precioBase,stock);
        this.talle= talle;
    }

    public Indumentaria(String codigo, String descripcion, double precioBase, int stock,int anulado, String talle) {

        super(TipoProducto.INDUMENTARIA,codigo, descripcion, precioBase,stock,anulado);
        this.talle= talle;
    }




    @Override
    public double calcularPrecioFinal() {
        // Por ejemplo, los libros tienen un impuesto menor (solo el 10%)
        return this.precioBase * 1.21;
    }

    @Override
    public void mostrarInfo() {
        super.mostrarInfo(); // Imprime el ID, Cod, Stock y Base
        System.out.println("│    Talle: " + talle);
        System.out.printf("│    PRECIO FINAL: $%.2f%n", calcularPrecioFinal());
        System.out.println("└────────────────────────────────────────────");
    }







}
