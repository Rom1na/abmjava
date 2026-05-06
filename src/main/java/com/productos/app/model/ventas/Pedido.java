package com.productos.app.model.ventas;

import java.util.ArrayList;
import java.util.List;
import java.time.LocalDateTime;


public class Pedido {

    private static int contadorPedidos = 0;
    private int idPedido;
    private LocalDateTime fecha;
    private List<ItemPedido> items;

    public Pedido() {
        this.idPedido = ++contadorPedidos;
        this.fecha = LocalDateTime.now();
        this.items =new ArrayList<>();

        }

    public Pedido(int id, String fecha) {
        this.idPedido = id;
        this.fecha= LocalDateTime.parse(fecha);
        this.items = new ArrayList<>();

        // contador sincronizado
        if (id > contadorPedidos) {
            contadorPedidos = id;
        }
    }








    public void agregarItem(ItemPedido item){
        items.add(item);
    }

    public double getTotal(){
        double total= 0;
        for (ItemPedido i : items) {
            total += i.getSubtotal();
        }
        return total;
    }

    public void mostrarTicket(){
        System.out.println("\n---TICKET DE VENTA---");
        System.out.println("Pedido Nro:"+ idPedido);
        System.out.println("Fecha: "+ fecha);
        System.out.println("---------------------");
        for (ItemPedido i : items){
            i.mostrarRenglon();

        }
        System.out.println("---------------------");
        System.out.printf("TOTAL GENERAL: $%.2f%n", getTotal());


    }

    public int getIdPedido(){ return  idPedido;}
    public List<ItemPedido> getItems(){return items;}

    public String toCSV(){
      return idPedido + "," + fecha + "," + getTotal();
    }



}
