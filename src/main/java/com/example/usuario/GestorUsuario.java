package com.example.usuario;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class GestorUsuario {

    private final Map<String, Usuario> usuariosRegistrados = new HashMap<>(); 
    Scanner scanner = new Scanner(System.in);
    Usuario usuario = new Usuario();
    
    public GestorUsuario() {
    }

    public boolean registrarUsuario() {
        System.out.print("Ingrese nombre de usuario: ");
        String nombreUsuario = scanner.nextLine();
        System.out.print("Ingrese contrasena: ");
        String contrasena = scanner.nextLine();

        if (usuariosRegistrados.containsKey(nombreUsuario)) {
            System.out.println("El nombre de usuario ya existe. Intente con otro.");
            return false;
        } else {
            Usuario nuevoUsuario = new Usuario(nombreUsuario, contrasena);
            usuariosRegistrados.put(nombreUsuario, nuevoUsuario);
            System.out.println("Usuario registrado exitosamente.");
            return true;
        }
        }
    

    public boolean verificarUsuario(String nombreUsuario, String contrasena) {
        Usuario usuario = usuariosRegistrados.get(nombreUsuario);
        if (usuario != null && usuario.getContrasena().equals(contrasena)) {
            return true;
        }else {
            System.out.println("Nombre de usuario o contrasena incorrectos.");
        }
        return false;


    }
}
