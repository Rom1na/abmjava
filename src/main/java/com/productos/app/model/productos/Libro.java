package com.productos.app.model.productos;

public class Libro extends Producto {
    public String getAutor() {
        return autor;
    }

    private String autor;

    public Libro(String codigo, String descripcion, double precioBase, int stock, String autor) {
        // 'super' llama al constructor de Producto para asignar ID, codigo, etc.
        super(TipoProducto.LIBRO,codigo, descripcion, precioBase,stock);
        this.autor = autor;
    }
    public Libro(String codigo, String descripcion, double precioBase, int stock,int anulado, String autor) {

        super(TipoProducto.LIBRO,codigo, descripcion, precioBase,stock,anulado);
        this.autor = autor;
    }

    @Override
    public double calcularPrecioFinal() {

        return this.precioBase * 1.10;
    }

    @Override
    public void mostrarInfo() {
        super.mostrarInfo(); // Imprime el ID, Cod, Stock y Base
        System.out.println("│    Autor: " + autor);
        System.out.printf("│    PRECIO FINAL: $%.2f%n", calcularPrecioFinal());
        System.out.println("└────────────────────────────────────────────");
    }


}
