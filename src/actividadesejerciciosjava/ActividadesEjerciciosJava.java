/**
 * Repositorio de Actividades y Ejercicios en Java
 * @author PAULADEJUANSEGURA
 */

package actividadesejerciciosjava;

// Clase principal Actividades Ejercicios Java
public class ActividadesEjerciciosJava {

    // Método main
    public static void main(String[] args) {
        
        /* =================================================================
        ==> Este Repositorio es para Actividades y Ejercicios en Java: <==
        ====================================================================
        Quita los comentarios, es decir, la doble barra de tipo '//'
        si quieres ejecutar la llamada a ese método, guarda el cambios y
        ejecutar el programa desde el método Main con el botón de 'RUN' 
        o con la tecla F6 en Netbeans para ver la salida por consola 
        de un Método por vez.
        
        Puedes volver a 'comentar' con la doble barra '//' cuando 
        ya no quieras ejecutar determinado método ni ver su salida por consola.
        ====================================================================
        */
        
        // Actividad 1.1. 'Hola Mundo' pero con clase Scanner para que salude al Usuario con su nombre.
        // HolaUsuario.saludoUsuario();
        
        // Actividad 1.2. Pedir números al usuario por teclado y mostrarlos
        // PedirNumeros.pedirYmostrarNumeros();
        
        // Actividad 1.3. Pedir al usuario su edad y mostrar la que tendrá el proximo año
        // EdadUsuario.edadActualyFutura();
         
        // Actividad 1.4. Pide año de nacimiento y calcula su edad.
        // EdadUsuario.fechaNacimiento();
        
        // Actividad 1.5.1. Comprobacion para demostrar el comportamiento del desbordamiento en Java de un tipo short 
        // El rango de una variable de tipo short va desde el valor mínimo -32768 hasta el valor máximo +32767
        // Desbordamiento.desbordamientoShort();
    
        // Actividad 1.5.2. -EXTRA- sobre el Desbordamiento en JAVA ¿Cómo hacer una operacion segura sin desbordamiento de tipos?
        // Desbordamiento.comprobacionNumerosShort();
    
        // Actividad 1.5.3. -EXTRA- Método que devuelve y que comprueba la suma Segura de dos SHORT y sino muestra un Error
        // Necesita dos parámetros short a y short b      
        // Vamos a hacer un manejo de errores con try y catch:
        /* try {
            short sumaParametros = Desbordamiento.sumaSegura((short)100, (short)185);
            System.out.println("sumaParametros de SHORT = "+ sumaParametros);
            short sumaParametros2 = Desbordamiento.sumaSegura((short)32500, (short)-185);
            System.out.println("sumaParametros2 de SHORT = "+ sumaParametros2);
            short sumaParametros3 = Desbordamiento.sumaSegura((short)32000, (short)-2000);
            System.out.println("SumaParametros3 de SHORT = " + sumaParametros3); // 32000 - 2000 = 30000
            short sumaError = Desbordamiento.sumaSegura((short)32768, (short)-32768);
        } catch (ArithmeticException e) {
            System.out.println("Error: Alguno de los paramétros no estaba dentro del rango o a la operacion no cabe dentro del rango. " + e.getMessage());
        }
        */
      
    }
    
    
    
}
