package com.CuentaBancaria;
/*
 * Paquete principal del proyecto, donde se agrupan las clases relacionadas con las cuentas bancarias.
 * En este caso, la clase Main se encuentra dentro del paquete com.CuentaBancaria
 */

import java.io.BufferedReader;   // sirve pa leer texto de la consola
import java.io.IOException;      // manejo de errores de entrada/salida
import java.io.InputStreamReader; // convierte los datos de teclado en texto

public class Main {
    /*
     * Clase principal del programa, encargada de ejecutar la simulación de una cuenta bancaria.
     * Aquí se ejecuta el metodo main que es el punto de entrada de la aplicación.
     */

    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        // lector pa la consola

        int opcionCuenta = 0, opcionOperacion = 0; // variables pa guardar opciones
        float saldo, tasa, cantidad; // variables pa saldo, tasa y cantidad
        Cuenta cuenta = null; // variable que puede ser cualquier tipo de cuenta

        do { // menu principal
            System.out.println("===== MENU PRINCIPAL =====");
            System.out.println("1. Cuenta de Ahorros");
            System.out.println("2. Cuenta Corriente");
            System.out.println("3. Salir");
            System.out.print("Seleccione una opción: ");
            opcionCuenta = Integer.parseInt(br.readLine()); // leemos opcion

            switch (opcionCuenta) {

                case 1: // cuenta de ahorros
                    System.out.println("\n--- Creando Cuenta de Ahorros ---");
                    System.out.print("Ingrese el saldo inicial: ");
                    saldo = Float.parseFloat(br.readLine());
                    System.out.print("Ingrese la tasa de interés anual (%): ");
                    tasa = Float.parseFloat(br.readLine());
                    cuenta = new CuentaAhorros(saldo, tasa); // creamos objeto
                    break;

                case 2: // cuenta corriente
                    System.out.println("\n--- Creando Cuenta Corriente ---");
                    System.out.print("Ingrese el saldo inicial: ");
                    saldo = Float.parseFloat(br.readLine());
                    System.out.print("Ingrese la tasa de interés anual (%): ");
                    tasa = Float.parseFloat(br.readLine());
                    cuenta = new CuentaCorriente(saldo, tasa); // creamos objeto
                    break;

                case 3: // salir
                    System.out.println("Gracias por usar el sistema bancario. ¡Hasta pronto!");
                    System.exit(0);
                    break;

                default:
                    System.out.println("Opción invalida, intente nuevamente.");
            }

            if (cuenta != null) { // si ya creamos una cuenta
                do { // menu de operaciones
                    System.out.println("\n===== MENU DE OPERACIONES =====");
                    System.out.println("1. Depositar");
                    System.out.println("2. Retirar");
                    System.out.println("3. Calcular Extracto Mensual");
                    System.out.println("4. Imprimir Información de la Cuenta");
                    System.out.println("5. Volver al menú principal");
                    System.out.print("Seleccione una opción: ");
                    opcionOperacion = Integer.parseInt(br.readLine());

                    switch (opcionOperacion) {

                        case 1:
                            System.out.print("Ingrese la cantidad a depositar: ");
                            cantidad = Float.parseFloat(br.readLine());
                            cuenta.depositar(cantidad); // depositamos
                            break;

                        case 2:
                            System.out.print("Ingrese la cantidad a retirar: ");
                            cantidad = Float.parseFloat(br.readLine());
                            if (cuenta instanceof CuentaCorriente) {
                                ((CuentaCorriente) cuenta).retira(cantidad); // retiramos
                            } else {
                                cuenta.retirar(cantidad); // retiramos
                            }
                            break;

                        case 3:
                            cuenta.extractoMensual(); // calculamos extracto
                            System.out.println("Extracto mensual calculado correctamente.");
                            break;

                        case 4:
                            cuenta.imprimir(); // mostramos info
                            break;

                        case 5:
                            System.out.println("Volviendo al menú principal...");
                            break;

                        default:
                            System.out.println("Opción inválida, intente nuevamente.");
                    }

                } while (opcionOperacion != 5);
            }

        } while (true); // bucle infinito hasta salir
    }
}
