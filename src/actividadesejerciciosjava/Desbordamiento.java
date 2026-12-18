/**
 * Repositorio de Actividades y Ejercicios en Java
 * @author PAULADEJUANSEGURA
 */
package actividadesejerciciosjava;

import java.util.Scanner;

public class Desbordamiento {
    
    public static void desbordamientoShort(){
        System.out.println("=== Actividad 1.5.1. Comprobacion para demostrar el comportamiento del desbordamiento en Java ===");
        short minimoValor = Short.MIN_VALUE;   // -32768
        short maximoValor = Short.MAX_VALUE;   // 32767

        System.out.println("Máximo valor de un tipo SHORT: " + maximoValor);
        System.out.println("Mínimo valor de un tipo SHORT: " + minimoValor);
        
        System.out.println("¿Que sucede con el 'Overflow' o 'Desbordamiento' en Java?");
        System.out.println("¿Que pasa si al valor máximo de un tipo SHORT le sumamos +1 :");
        maximoValor++;
        System.out.println("El valor máximo de un tipo SHORT que era 32767 + 1 = " + maximoValor);
        System.out.println("Conclusión: Al desbordarse el numero máximo de un tipo de variable, damos la vuelta por el otro extremo.");
        
        System.out.println("¿Que pasa si al valor minimo de un tipo SHORT le restamos -1 :");
        minimoValor--;
        System.out.println("El valor mínimo de un tipo SHORT que era -32768 - 1 = " + minimoValor);
        System.out.println("Conclusión: Al desbordarse el numero mínimo de un tipo de variable, damos la vuelta por el otro extremo.");
        
        System.out.println("Por tanto hemos visto que el valor máximo positivo 32767 + 1 = NOS DA NEGATIVO por el otro extremo " + maximoValor);
        System.out.println("Por tanto hemos visto que el valor mínimo negativo -32768 - 1 = NOS DA POSITIVO por el otro extremo " + minimoValor);
    
    // Cerramos Método de la Actividad 1.5.1. sobre el Desbordamiento de tipos en JAVA
    }

    public static void comprobacionNumerosShort(){
        System.out.println("=== Actividad 1.5.2. =EXTRA= Desbordamiento en JAVA ¿Cómo hacer una operacion segura sin desbordamiento de tipos? ===");
        // Declaramos e inicializamos dos variables de tipo SHORT
        short min = Short.MIN_VALUE;   // -32768
        short max = Short.MAX_VALUE;   // +32767
        System.out.println("Introduce un primer numero para hacer la suma: ");
        Scanner tecladoNum = new Scanner(System.in);
        int numero1 = tecladoNum.nextInt();
        System.out.println("Introduce un segundo numero para hacer la suma: ");
        int numero2 = tecladoNum.nextInt();
        int suma = numero1 + numero2;
        if (numero1 > max || numero1 < min || numero2 > max || numero2 < min){
            System.out.println("Error: los numeros deben estar entre " + min + " y " + max);
            System.out.println("Alguno de los dos numeros o los dos han provocoado un Desbordamiento de short");
        } else {
            System.out.println("numero1 = " + numero1);
            System.out.println("numero2 = " + numero2);
            System.out.println("La suma de los 2 numeros short caben en un integer = " + suma);
        }
        tecladoNum.close();
        // Comentario que explica la 'Lógica' de este programa:
        /*
        * Actividad 1.5.2 EXTRA: suma segura que evita el desbordamiento de short.
        *
        * Lógica del programa:
        *  1. Se guardan en dos variables short los límites del tipo short:
        *     mínimo (-32768) y máximo (+32767).
        *  2. Se piden por teclado dos números y se leen como int, que tiene mucho más
        *     rango que short, para poder detectar los valores que no caben en un short después.
        *  3. Se calcula la suma en int, así que el cálculo en sí nunca desborda.
        *     Podríamos mostrarlo si quisieramos. 
        *     Pero lo que queremos es que solo puedan sumarse o restarse números que entrasen
        *     dentro los rangos mínimo (-32768) y máximo (+32767) del tipo short.
        *  4. Se valida cada número de entrada: si CUALQUIERA de los dos es mayor que el
        *     máximo o menor que el mínimo de un short (condiciones unidas con OR ||),
        *     se muestra un error indicando el rango permitido del SHORT y no se muestra la suma.
        *  5. Si los dos números están dentro del rango del SHORT, se muestran ambos y su suma.
        *     La suma puede superar el rango de un short (por ejemplo 32767 + 32767),
        *     pero caben en un int, por lo que el resultado es correcto.
        *  6. Aclaración: Lo que se pretende es que los números dados por el usuario no superen
        *     los valores mínimo (-32768) y máximo (+32767) del short.
        *     Lo que NO importa o lo que da igual es que el resultado de su suma 
        *     si sea superior a un short. No pasa nada porque si que nos caben en un integer (int).        * 
        */
        // Cerramos Método de la Actividad 1.5.2.
    }
    
    public static short sumaSegura(short a, short b) {
        System.out.println("=== Actividad 1.5.3. -EXTRA- Método que devuelve y que comprueba la suma Segura de dos SHORT y sino muestra un Error. ===");
        System.out.println("Ahora vamos a sumar dos SHORT y comprobaremos que la suma de ambos tambien cabe en un SHORT.");
        System.out.println("Valor del parametro short a = " + a);
        System.out.println("Valor del parametro short b = " + b);
        int suma = a + b;
        if (suma > Short.MAX_VALUE || suma < Short.MIN_VALUE) {
            throw new ArithmeticException("Desbordamiento de short");
        }
        return (short) suma;
    
        /*
        * Suma dos valores short y comprueba que el resultado también cabe en un short.
        *
        * Funcionamiento:
        *  - Los dos parámetros se promueven a int al sumarlos, así que la operación
        *    se calcula en int y no puede desbordar.
        *  - Si el resultado queda fuera del rango de un short (-32768 a 32767),
        *    se lanza una ArithmeticException en lugar de devolver un valor
        *    "dado la vuelta" sin avisar.
        *  - Si el resultado cabe, se convierte de nuevo a short con un cast
        *    explícito y se devuelve.
        *
        * @param a primer sumando (short)
        * @param b segundo sumando (short)
        * @return la suma de a y b como short, si está dentro del rango
        * @throws ArithmeticException si la suma 
        *         supera Short.MAX_VALUE 
        *        o es menor que Short.MIN_VALUE
        * 
        */
        // Cerramos Método sumaSegura de Short      
    }
      
}