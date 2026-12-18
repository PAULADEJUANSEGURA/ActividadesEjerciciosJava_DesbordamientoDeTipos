# Actividades y Ejercicios en Java

Repositorio de actividades y ejercicios de iniciación a Java.
**Autora:** PAULADEJUANSEGURA

Cada actividad es un método `static` dentro de su propia clase, y todas se ejecutan desde el método `main` de la clase principal `ActividadesEjerciciosJava`.

---

## Índice

1. [Estructura del repositorio](#estructura-del-repositorio)
2. [Cómo ejecutar una actividad](#cómo-ejecutar-una-actividad)
3. [Resumen de actividades](#resumen-de-actividades)
4. [Actividades 1.1 a 1.4](#actividades-11-a-14)
5. [Actividades de desbordamiento (1.5.1, 1.5.2 y 1.5.3)](#actividades-de-desbordamiento-151-152-y-153)

Las Actividades 1.1 , 1.2, 1.3 y 1.4 son sencillas. Sin embargo, estudio de las Actividades de desbordamiento son complejas. En este Repositorio es principalmente interesante el estudio del DESBORDAMIENTO de tipos.

---

## Estructura del repositorio

Todas las clases pertenecen al paquete `actividadesejerciciosjava`.

| Archivo | Contenido |
|---|---|
| `ActividadesEjerciciosJava.java` | Clase principal con el método `main` desde el que se lanzan las actividades |
| `HolaUsuario.java` | Actividad 1.1 |
| `PedirNumeros.java` | Actividad 1.2 |
| `EdadUsuario.java` | Actividades 1.3 y 1.4 |
| `Desbordamiento.java` | Actividades 1.5.1, 1.5.2 y 1.5.3 |

---

## Cómo ejecutar una actividad

El `main` tiene todas las llamadas **comentadas** con `//`. Para ejecutar una actividad:

1. Quita la doble barra `//` de la línea de la actividad que quieras probar.
2. Guarda los cambios.
3. Ejecuta el programa desde la clase `ActividadesEjerciciosJava` con el botón **Run** o con la tecla **F6** en NetBeans.
4. Vuelve a comentar la línea cuando no quieras ver su salida.

Conviene ejecutar **un método cada vez** para ver su salida por consola con claridad.

```java
public static void main(String[] args) {
    // HolaUsuario.saludoUsuario();
    // PedirNumeros.pedirYmostrarNumeros();
    // EdadUsuario.edadActualyFutura();
    // EdadUsuario.fechaNacimiento();
    // Desbordamiento.desbordamientoShort();
    // Desbordamiento.comprobacionNumerosShort();
    // Desbordamiento.sumaSegura(...);   // necesita dos parámetros short
}
```

---

## Resumen de actividades

| Actividad | Clase | Método | Qué hace |
|---|---|---|---|
| 1.1 | `HolaUsuario` | `saludoUsuario()` | "Hola Mundo" personalizado con el nombre del usuario |
| 1.2 | `PedirNumeros` | `pedirYmostrarNumeros()` | Pide un `int` y un `double` por teclado y los muestra |
| 1.3 | `EdadUsuario` | `edadActualyFutura()` | Pide la edad y muestra la del próximo año |
| 1.4 | `EdadUsuario` | `fechaNacimiento()` | Pide año actual y año de nacimiento y calcula la edad |
| 1.5.1 | `Desbordamiento` | `desbordamientoShort()` | Demuestra el desbordamiento de un `short` |
| 1.5.2 (extra) | `Desbordamiento` | `comprobacionNumerosShort()` | Valida que los números introducidos caben en un `short` |
| 1.5.3 (extra) | `Desbordamiento` | `sumaSegura(short a, short b)` | Suma dos `short` y lanza un error si el resultado no cabe en un `short` |

---

## Actividades 1.1 a 1.4

### Actividad 1.1: Hola Mundo con `Scanner`

**Clase:** `HolaUsuario` · **Método:** `saludoUsuario()`

Es el clásico "Hola Mundo", pero personalizado. Se pide el nombre al usuario con un `Scanner`, se lee con `nextLine()` y se muestra un saludo de bienvenida.

- Conceptos: entrada por teclado con `Scanner`, lectura de un `String`, concatenación de texto.

### Actividad 1.2: Pedir números y mostrarlos

**Clase:** `PedirNumeros` · **Método:** `pedirYmostrarNumeros()`

Pide al usuario un número entero (`int`) con `nextInt()` y un número con decimales (`double`) con `nextDouble()`. Después muestra ambos por consola.

- Conceptos: tipos `int` y `double`, lectura de distintos tipos con `Scanner`.
- Nota: en configuración regional española, los decimales se escriben con **coma** (`3,14`) y no con punto.

### Actividad 1.3: Edad actual y edad futura

**Clase:** `EdadUsuario` · **Método:** `edadActualyFutura()`

Pide la edad del usuario, la muestra y, tras incrementarla con `edadUsuario++`, muestra la edad que tendrá el año que viene.

- Conceptos: operador de incremento `++`.

### Actividad 1.4: Calcular la edad a partir del año de nacimiento

**Clase:** `EdadUsuario` · **Método:** `fechaNacimiento()`

Pide el año actual y el año de nacimiento, y calcula la edad con la resta `fechaActual - fechaNacimiento`.

- Conceptos: operaciones aritméticas con `int`.

---

## Actividades de desbordamiento (1.5.1, 1.5.2 y 1.5.3)

**Clase:** `Desbordamiento`

Este bloque trata sobre el **desbordamiento (overflow)** de tipos numéricos en Java, usando como ejemplo el tipo `short`. Las tres actividades van de menor a mayor complejidad: primero se **demuestra** el problema, después se **evita** validando la entrada y, por último, se **protege una operación** lanzando una excepción.

### Conceptos previos

#### El rango del tipo `short`

Un `short` es un entero de **16 bits con signo** (complemento a dos).

| Constante | Valor | Equivale a |
|---|---|---|
| `Short.MIN_VALUE` | **-32768** | -2¹⁵ |
| `Short.MAX_VALUE` | **+32767** | 2¹⁵ - 1 |

#### ¿Qué es el desbordamiento?

Es lo que ocurre cuando una operación produce un valor fuera del rango del tipo. En Java **no se lanza ninguna excepción**: el valor "da la vuelta" por el otro extremo sin avisar.

| Operación | Resultado esperado | Resultado real (`short`) |
|---|---|---|
| `32767 + 1` | 32768 | **-32768** |
| `-32768 - 1` | -32769 | **+32767** |

#### Paso de `short` a `int`

En Java, al operar con `short` (o `byte`), los operandos se **promueven a `int`** antes de calcular. Por eso:

- La suma de dos `short` se calcula en `int` y **no desborda** mientras se calcula.
- Para guardar el resultado de nuevo en un `short` hace falta un **'casting' explícito**: `(short) suma`.
- Los literales numéricos como `30000` son `int`, así que al llamar a un método que pide `short` hay que escribir `(short) 30000`.

---

### Actividad 1.5.1: Demostrar el desbordamiento

**Método:** `desbordamientoShort()`

**Objetivo:** comprobar en la práctica qué le pasa a un `short` cuando se sale de su rango.

**Lógica:**

1. Se declaran dos variables con los límites del tipo: `minimoValor = Short.MIN_VALUE` y `maximoValor = Short.MAX_VALUE`.
2. Se muestran ambos valores por consola.
3. Se incrementa el máximo (`maximoValor++`): 32767 + 1 da **-32768**.
4. Se decrementa el mínimo (`minimoValor--`): -32768 - 1 da **+32767**.
5. Se concluye que al desbordarse un extremo el valor "da la vuelta" por el **otro extremo**.

**Salida esperada (resumen):**

```
Máximo valor de un tipo SHORT: 32767
Mínimo valor de un tipo SHORT: -32768
El valor máximo de un tipo SHORT que era 32767 + 1 = -32768
El valor mínimo de un tipo SHORT que era -32768 - 1 = 32767
```

Los operadores `++` y `--` incluyen un cast implícito, por eso este código compila. En cambio, `short a = max + 1;` **no compila** sin cast explícito, porque `max + 1` es un `int`.

---

### Actividad 1.5.2 (extra): Validar que los números introducidos caben en un `short`

**Método:** `comprobacionNumerosShort()`

**Objetivo:** que **los números que introduce el usuario** no superen el máximo ni bajen del mínimo de un `short`. No importa que la **suma** sea mayor que un `short`, porque se calcula en `int` y cabe sin problema.

**Lógica:**

1. Se guardan los límites del tipo `short` en `min` y `max`.
2. Se piden dos números por teclado y se leen como `int`, que tiene mucho más rango, para poder detectar los valores que no caben en un `short`.
3. Se calcula la suma en `int`, por lo que el cálculo nunca desborda.
4. Se valida **cada número de entrada**:

   ```java
   if (numero1 > max || numero1 < min || numero2 > max || numero2 < min) {
       // error: algún número está fuera del rango de un short
   } else {
       // se muestran los dos números y su suma
   }
   ```

   Basta con que **cualquiera** de los dos números esté fuera de rango (condiciones unidas con `||`) para mostrar el error.
5. Si ambos números están dentro del rango, se muestran los dos y su suma.

**Ejemplos:**

| Entrada 1 | Entrada 2 | Resultado |
|---|---|---|
| 100 | 200 | Correcto, suma = 300 |
| 32767 | 32767 | Correcto, suma = 65534 (cabe en `int`) |
| 40000 | 5 | Error: el primer número no es un `short` válido |
| -40000 | 5 | Error: el primer número no es un `short` válido |

**Importante:** esta actividad valida las **entradas**, no el resultado. Por eso `32767 + 32767 = 65534` es una suma válida: el resultado es un `int` y no se guarda en un `short`.

**Sobre los operadores lógicos:** todos los términos de la condición van unidos con `||`. Si se mezclan `||` y `&&` sin paréntesis, `&&` se evalúa primero y la condición deja de detectar casos como `-40000` y `5`.

---

### Actividad 1.5.3 (extra): Suma segura de dos `short`

**Método:** `public static short sumaSegura(short a, short b)`

**Objetivo:** sumar dos valores `short` y garantizar que el **resultado** también cabe en un `short`. Si no cabe, el método lanza una excepción en lugar de devolver un valor "dado la vuelta".

A diferencia de la 1.5.2, aquí los parámetros ya son `short`, así que siempre están en rango. Lo único que puede salirse es el **resultado de la suma**, y eso es lo que se comprueba.

**Lógica:**

```java
public static short sumaSegura(short a, short b) {
    int suma = a + b;                                         // 1. se suma en int
    if (suma > Short.MAX_VALUE || suma < Short.MIN_VALUE) {   // 2. se comprueba el rango
        throw new ArithmeticException("Desbordamiento de short");
    }
    return (short) suma;                                      // 3. cast explícito a short
}
```

1. Los parámetros se promueven a `int` y se suman, por lo que la operación no puede desbordar.
2. Si el resultado está fuera del rango de un `short`, se lanza una `ArithmeticException`.
3. Si cabe, se convierte de nuevo a `short` con un cast explícito y se devuelve.

El método imprime además por consola los valores de `a` y `b` para seguir la ejecución.

#### Cómo llamarlo desde `main`

Como el método es `static` y está en el mismo paquete, se llama con el nombre de la clase y no hace falta `import`. Como puede lanzar una excepción, se usa un bloque `try/catch`:

```java
try {
    short sumaParametros = Desbordamiento.sumaSegura((short) 100, (short) 185);
    System.out.println("sumaParametros de SHORT = " + sumaParametros);        // 285

    short sumaParametros2 = Desbordamiento.sumaSegura((short) 32500, (short) -185);
    System.out.println("sumaParametros2 de SHORT = " + sumaParametros2);      // 32315

    short sumaParametros3 = Desbordamiento.sumaSegura((short) 32000, (short) -2000);
    System.out.println("sumaParametros3 de SHORT = " + sumaParametros3);      // 30000

    short sumaError = Desbordamiento.sumaSegura((short) 32768, (short) -32768);
} catch (ArithmeticException e) {
    System.out.println("Error: " + e.getMessage());
}
```

**Resultados de los ejemplos:**

| Llamada | Suma en `int` | Resultado |
|---|---|---|
| `sumaSegura(100, 185)` | 285 | Devuelve **285** |
| `sumaSegura(32500, -185)` | 32315 | Devuelve **32315** |
| `sumaSegura(32000, -2000)` | 30000 | Devuelve **30000** |
| `sumaSegura((short) 32768, (short) -32768)` | -65536 | Lanza `ArithmeticException` |

En el último caso, `(short) 32768` no es 32768: como ese valor no cabe en un `short`, el cast lo **desborda** y se convierte en **-32768**. Es decir, la suma es `-32768 + (-32768) = -65536`, que queda por debajo de `Short.MIN_VALUE` y provoca la excepción. Es un buen ejemplo de que el propio cast puede producir desbordamiento sin avisar.

El bloque `try/catch` captura la excepción y muestra un mensaje en lugar de detener el programa.

---

### Comparativa de las tres actividades

| | 1.5.1 | 1.5.2 | 1.5.3 |
|---|---|---|---|
| **Objetivo** | Demostrar el desbordamiento | Validar las entradas | Proteger el resultado de una operación |
| **Qué se comprueba** | Nada, solo se observa | Que cada número introducido cabe en un `short` | Que la suma cabe en un `short` |
| **Datos de entrada** | Valores fijos | Teclado (`Scanner`) | Parámetros del método |
| **Cómo se reacciona** | Se muestra el valor "dado la vuelta" | Mensaje de error con `if/else` | `ArithmeticException` capturada con `try/catch` |
| **Tipo de retorno** | `void` | `void` | `short` |

### Ideas clave

- El desbordamiento en Java **no produce error**: el valor da la vuelta en silencio.
- Operar en un tipo mayor (`int`) y **comprobar el rango antes** de convertir es la forma de evitarlo.
- Un cast a un tipo menor puede desbordar sin avisar, así que hay que comprobar antes de convertir.
- Para tipos `int` y `long`, Java ofrece `Math.addExact(a, b)`, que lanza `ArithmeticException` al desbordar. Para `short` no existe, y por eso `sumaSegura` hace esa comprobación a mano.