package com.productos.app.utils;
import com.productos.app.model.productos.Libro;

import  java.util.Scanner;

public class Consola {
    private  static  final Scanner scanner = new Scanner(System.in);

    public static  String leerTexto(String msj){
        System.out.println(msj + ": ");
        return  scanner.nextLine();

    }


    public static double leerDouble(String msj){
        while (true){
            try{
                System.out.println(msj + ": ");
                return Double.parseDouble(scanner.nextLine());
            }catch (NumberFormatException e){
                System.out.println("❌ Error: Por favor, ingresá un número válido (ej: 1500.50)");
            }
        }
    }

    public static int leerInt(String mensaje) {
        int numero = 0;
        boolean esValido = false;

        while (!esValido) {
            try {
                System.out.print(mensaje + ": ");
                String entrada = scanner.nextLine(); // Lee como String para limpiar el buffer
                numero = Integer.parseInt(entrada);  // Intenta la conversión
                esValido = true;                     // Si llega acá, el número es correcto
            } catch (NumberFormatException e) {
                System.out.println("❌ Error: Por favor, ingresá un número entero válido.");
            }
        }
        return numero;
    }

    public static void esperarEnter() {
        try {

            if (System.in.available() > 0) {
                scanner.nextLine();
            }
        } catch (Exception e) {
            // Si falla, no pasa nada
        }

        System.out.println("\n[Presioná ENTER para volver al menú]");
        scanner.nextLine(); // La espera real (un solo toque)
    }







}
