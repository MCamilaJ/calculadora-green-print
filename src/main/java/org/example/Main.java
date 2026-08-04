package org.example;
import java.util.HashMap;
import java.util.InputMismatchException;
import java.util.Scanner;
import static java.lang.IO.println;
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {

        Scanner input = new Scanner(System.in);
        println("\nBienvenido a la calculadora\n");

        int opcion = 0;

        HashMap<Integer, String > cancionesGrenn = new HashMap<>();
        cancionesGrenn.put(958, "\n Estaba por las nubes cuando te recorde...");
        cancionesGrenn.put(9859, "\n Siempre con Dios pa' que no me soltara");
        cancionesGrenn.put(2, "\n No quiero verte con alguien mas, que no sea yo");

        do {

            println("Por favor introduza un codigo, ingrese un numero con la operacion matematica basica o presione un numero mayor a cinco si desea finalizar");
            println("\n 1. Codigo \n 2. Suma \n 3. Resta \n 4. Multiplicacion \n 5. Division");

            opcion = input.nextInt();

            float numeroUno;
            float numeroDos;
            float resultado;
            int codigoGreen;

            try {
                switch (opcion){
                    case 1:
                        println("Bienvenido a las canciones del Green Print, por favor ingrese su codigo");
                        codigoGreen = input.nextInt();
                        println(cancionesGrenn.get(codigoGreen));
                        break;
                    case 2:
                        println("\nBienvenido\nIngrese el primer numero");
                        numeroUno = input.nextFloat();
                        println("\nIngrese el segundo numero");
                        numeroDos = input.nextFloat();
                        println("Sumando...");
                        resultado = numeroUno + numeroDos;
                        println("El resultado es = " + resultado);
                        break;
                    case 3:
                        println("\nBienvenido\nIngrese el primer numero");
                        numeroUno = input.nextFloat();
                        println("\nIngrese el segundo numero");
                        numeroDos = input.nextFloat();
                        println("Restando...");
                        resultado = numeroUno - numeroDos;
                        println("El resultado es = " + resultado);
                        break;
                    case 4:
                        println("\nBienvenido\nIngrese el primer numero");
                        numeroUno = input.nextFloat();
                        println("\nIngrese el segundo numero");
                        numeroDos = input.nextFloat();
                        println("Multiplicando...");
                        resultado = numeroUno * numeroDos;
                        println("El resultado es = " + resultado);
                        break;
                    case 5:
                        println("\nBienvenido\nIngrese el primer numero");
                        numeroUno = input.nextFloat();
                        println("\nIngrese el segundo numero");
                        numeroDos = input.nextFloat();
                        println("Diviendo...");
                        resultado = numeroUno / numeroDos;
                        println("El resultado es = " + resultado);
                        break;
                    default:
                        println("Gracias por usar nuestro sistema, feliz dia");
                }
            }catch (InputMismatchException e){
                println("Inserta un numero");
                input.next();
            };

        }while (opcion >= 1 && opcion <= 5);
        input.close();
    }
}
