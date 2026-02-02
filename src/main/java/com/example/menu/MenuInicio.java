package com.example.menu;

import java.util.InputMismatchException;
import java.util.Scanner;

import com.example.cuenta.Cuenta;
import com.example.usuario.GestorUsuario;

public class MenuInicio extends Menu {
    boolean ciclo = true;
    GestorUsuario gestorUsuario = new GestorUsuario();
    Scanner scanner = new Scanner(System.in);
    Cuenta cuenta = new Cuenta();

    public void mostrar(){
        while (ciclo){
            System.out.println("----- Menu Inicio -----");
            System.out.println("1. Registrar Usuario");
            System.out.println("2. Iniciar Sesion");
            System.out.println("3. Salir");
            System.out.print("Seleccione una opcion: ");
            System.out.println(" ingrese opcion: ");

            try {
                int opcion = scanner.nextInt();
                scanner.nextLine();

                switch (opcion) {
                    case 1:
                        gestorUsuario.registrarUsuario();
                        break;
                    case 2:
                        System.out.print("Ingrese nombre de usuario: ");
                        String nombreUsuario = scanner.nextLine();
                        System.out.print("Ingrese contrasena: ");
                        String contrasena = scanner.nextLine();

                        if (gestorUsuario.verificarUsuario(nombreUsuario, contrasena)) {
                            System.out.println("Inicio de sesion exitoso.");
                            MenuCuenta menuCuenta = new MenuCuenta();
                            menuCuenta.mostrar();
                        }  else {
                            System.out.println("Nombre de usuario o contraseña incorrectos.");
                        }
                        break;
                    case 3:
                        System.out.println("Saliendo del programa.");
                        ciclo = false;
                        break;
                    default:
                        System.out.println("Opcion invalida. Intente nuevamente.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Entrada invalida. Por favor, ingrese un numero.");
                scanner.nextLine(); // Limpiar el buffer
            }

                        }
        }
    }



