package com.example.menu;

import java.util.Scanner;

import com.example.cuenta.Cuenta;
import com.example.cuenta.Transaccion;


public class MenuCuenta extends Menu {
   private final Scanner scanner;
   Cuenta cuenta = new Cuenta();

    Transaccion transaccion = new Transaccion();

    public MenuCuenta() {
        this.scanner = new Scanner(System.in);
    }

    public void mostrar() {
        int opcion;
        do {
            System.out.println("----- Menu Cuenta -----");
            System.out.println("1. Ver Saldo");
            System.out.println("2. Depositar");
            System.out.println("3. Retirar");
            System.out.println("4. Convertir a Dolar (USD)");
            System.out.println("5. Convertir a Euro (EUR)");
            System.out.println("6. Salir");
            System.out.print("Seleccione una opcion: ");
            opcion = scanner.nextInt();

            switch (opcion) {
                case 1:
                    System.out.println("Saldo actual: " + cuenta.verSaldo());
                    break;
                case 2:
                    cuenta.depositar();
                    break;
                case 3:
                    cuenta.retirar();
                    break;
                case 4:
                    transaccion.convertirdolar();
                    break;
                case 5:
                    transaccion.convertireuro();
                    break;
                case 6:
                    System.out.println("Saliendo del menu de cuenta.");
                    break;
                default:
                    System.out.println("Opcion invalida. Intente nuevamente.");
            }
        } while (opcion != 6);
    }
}