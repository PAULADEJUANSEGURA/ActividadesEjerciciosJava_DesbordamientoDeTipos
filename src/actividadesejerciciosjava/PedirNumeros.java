/**
 * Repositorio de Actividades y Ejercicios en Java
 * @author PAULADEJUANSEGURA
 */
package actividadesejerciciosjava;

import java.util.Scanner;

public class PedirNumeros {
    public static void pedirYmostrarNumeros(){
        System.out.println("=== Actividad 1.2. Pedir números al usuario por teclado y mostrarlos. ===");
        System.out.println("Introduce un número entero (integer o int) es decir sin decimales: ");
        Scanner tecladoNum1 = new Scanner(System.in);
        int numeroUsuario1 = tecladoNum1.nextInt();
        System.out.println("Introduce un número double, es decir, con decimales marcandolos con una coma ',': ");
        Scanner tecladoNum2 = new Scanner(System.in);
        double numeroUsuario2 = tecladoNum2.nextDouble();
        System.out.println("Tu entero integer es numeroUsuario1 = " + numeroUsuario1);
        System.out.println("Tu numero con decimales double es numeroUsuario2 = " + numeroUsuario2);
        // Cerramos los Scanner
        tecladoNum1.close();
        tecladoNum2.close();
    }// Cerramos Método    
} // Cerramos Clase
