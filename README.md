# 📦 Sistema de Administración de Ventas - Talento Tech

Este repositorio contiene la pre-entrega del trabajo Práctico del curso Java Back End de Talento Tech 2026.

Es una aplicación de consola desarrollada en **Java** para la gestión de productos y pedidos.

## 🛠️ Tecnologías Utilizadas
* **Lenguaje:** Java 21 (JDK 21)
* **IDE:** IntelliJ IDEA Community Edition
* **Persistencia:** Archivos CSV para almacenamiento de datos.
* **Despliegue:** Preparado para ejecución en entornos JVM.

## 🧱 Estructura de Clases y POO
El proyecto utiliza el paradigma de  Programación Orientada a Objetos:

### 🔄 Polimorfismo
Aunque todos los artículos se gestionan en una lista única de tipo `Producto`, el cálculo del precio de venta se resuelve en **tiempo de ejecución** según la clase hija:

* **Método `calcularPrecioFinal()`**: Redefinido (`@Override`) en cada subclase:
    

### 🧬 Herencia y Encapsulamiento
* **Clase Madre (`Producto`)**: Centraliza atributos como `código`, `descripción` y `precioBase`.
* **Clases Hijas**: `Comestible`, `Indumentaria` y `Libro`.
* **Protección de Datos**: Atributos privados con acceso mediante Getters/Setters y validación de estados (como bajas lógicas).

## 📋 Funcionalidades Principales
1. **Gestión de Inventario**: Carga, listado y eliminación (lógica) de productos, 
2. **Carga de Pedidos**: Interfaz interactiva para registrar ventas.
3. **Stock**: el stock se inicia al crear el producto, se resta con los pedidos.El sistema cuenta con un módulo de gestión de stock  
4. **Persistencia CSV**: Lectura automática al iniciar y guardado al salir.


## 📂 Formato del CSV
El sistema procesa los datos siguiendo este esquema de columnas:
`TIPO,CODIGO,DESCRIPCION,PRECIO_BASE,STOCK,ANULADO,ESPECIFICO`

## Comentario: 
 En algunas oportunidades se genera un bug en  esperarEnter() - cuya funcion es esperar a que el usuario digite enter para volver al menu después de la respuesta de las funciones-
 que hace que se tenga que presionar 2 veces para avanzar y que el menu tome el enter como respuesta.Entiendo que es un problema del buffer con el scanner.nextLine() o de lógica de
 de funcionamiento dentro del loop principal.
 Sigo trabjando en la solucion y de todas maneras el programa funciona.