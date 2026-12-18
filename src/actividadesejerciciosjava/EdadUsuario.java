/**
 * Repositorio de Actividades y Ejercicios en Java
 * @author PAULADEJUANSEGURA
 */
package actividadesejerciciosjava;

import java.util.Scanner;

public class EdadUsuario {
    
    public static void edadActualyFutura(){
        System.out.println("=== Actividad 1.3. Pedir al usuario su edad y mostrar la que tendrá el proximo año ===");
        System.out.println("=> Introduce tu edad: ");
        Scanner tecladoEdad = new Scanner(System.in);
        int edadUsuario = tecladoEdad.nextInt();
        System.out.println("Tu edad este año es de... " + edadUsuario);
        edadUsuario++;
        System.out.println("Tu edad el año que viene será de..." + edadUsuario);
        tecladoEdad.close();
    // Cerramos Método Actividad 1.3.
    }
    
    public static void fechaNacimiento(){
        System.out.println("=== Actividad 1.4. Pide año de nacimiento y calcula su edad. ===");
        System.out.println("=> Introduce el año actual: ");
        Scanner teclado1 = new Scanner(System.in);
        int fechaActual = teclado1.nextInt();
        System.out.println("=> Introduce el año de nacimiento: ");
        Scanner teclado2 = new Scanner(System.in);
        int fechaNacimiento = teclado2.nextInt();
        System.out.println("Tu edad es " + (fechaActual - fechaNacimiento) + "  años.");
        teclado1.close();
        teclado2.close();
     // Cerramos Método Actividad 1.4
    } 
    
// Cerramos Clase EdadUsuario
}
    
    
