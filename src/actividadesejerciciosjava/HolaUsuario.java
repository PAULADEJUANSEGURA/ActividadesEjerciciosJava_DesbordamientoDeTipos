/**
 * Repositorio de Actividades y Ejercicios en Java
 * @author PAULADEJUANSEGURA
 */
package actividadesejerciciosjava;

import java.util.Scanner;


public class HolaUsuario {
     
    public static void saludoUsuario(){
        System.out.println("=== Actividad 1.1. con saludo PERSONALIZADO con el nombre del Usuario ===");
        System.out.println("Introduce tu nombre: ");
        Scanner teclado = new Scanner(System.in);
        String nombreUsuario = teclado.nextLine();
        System.out.println("Hola mundo! Bienvenido usuario: " + nombreUsuario);
        teclado.close();
    } // Cierre del metodo saludoUsuario()
} // Cierre de la Clase
