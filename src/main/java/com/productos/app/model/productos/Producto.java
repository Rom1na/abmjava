package com.productos.app.model.productos;

public abstract class Producto {
    // Motor del ID: vive en la clase, no en el objeto
    private static int contadorId = 0;

    // Atributos de instancia
    protected final int id;      // ID técnico (interno)
    protected String codigo;     // Código de negocio (ej: "TEC-001")
    protected final TipoProducto tipo;
    protected int stock;
    protected int anulado = 0;
    protected String descripcion;
    protected double precioBase;


    //Constructor

    public Producto(TipoProducto tipo, String codigo, String descripcion, double precioBase, int stock) {
        this.id = ++contadorId; // Cada vez que nace un producto,suma 1
        this.codigo = codigo;
        this.descripcion = descripcion;
        this.precioBase = precioBase;
        this.tipo = tipo;
        this.stock = stock;

    }

    //version para  lectura desde csv
    public Producto(TipoProducto tipo, String codigo, String descripcion, double precioBase, int stock,int anulado) {
        this.id = ++contadorId; // Cada vez que nace un producto,suma 1
        this.codigo = codigo;
        this.descripcion = descripcion;
        this.precioBase = precioBase;
        this.tipo = tipo;
        this.stock = stock;
        this.anulado= anulado;

    }






    //Metodos

    public int getStock() {
        return stock;
    }

    public int isAnulado() {
        return anulado;
    }

    public void setAnulado(int anulado) {
        this.anulado = anulado;
    }



    public String getCodigo() {
        return codigo;
    }
    public String getDescripcion() {
        return descripcion;
    }
    public double getPrecioBase() {
        return precioBase;
    }

    public TipoProducto getTipo() {
        return tipo;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public void setPrecioBase(double precioBase) {
        this.precioBase = precioBase;
    }



    public void restarStock(int cantidad) {
        if (this.stock >= cantidad) {
            this.stock -= cantidad;
        }
    }

    public void sumarStock(int cantidad) {
            this.stock += cantidad;

    }





    // Método abstracto: cada hijo define CÓMO se calcula su precio final
    public abstract double calcularPrecioFinal();

    // Método común para todos
    public void mostrarInfo() {
        System.out.println("\n┌─── [" + id + "] " + descripcion.toUpperCase());
        System.out.println("│    Cod: " + codigo);
        System.out.println("│    Stock: " + stock + " unidades");
        // El precio lo dejamos para el final o lo mostramos acá
        System.out.printf("│    Precio Base: $%.2f%n", precioBase);
    }

    // Getter para el ID (no hay setter porque es final)
    public int getId() { return id; }
}


