package com.example.cuenta;

import java.util.Scanner;

public class  Cuenta{
    private double saldo;
    private double cantidad;

public Cuenta(){    
    this.saldo = 0;
}

public double getSaldo(){
    return saldo;
}

public void depositar () {
    System.out.println("ingrese la cantidad a depositar: ");
    Scanner scanner = new Scanner(System.in); 
    this.cantidad = scanner.nextDouble();
    if (cantidad > 0){
        saldo += cantidad;
        System.out.println("Deposito exitoso. Saldo actual: " + saldo);
} else {
    System.out.println("cantidad invalida. El deposito debe ser mayor a cero.");
}
}

public double verSaldo(){
    return saldo;
}

public boolean  retirar() {
    System.out.println("ingrese la cantidad a retirar: ");
    Scanner scanner = new Scanner(System.in); 
    this.cantidad = scanner.nextDouble();
    if (cantidad > 0 && cantidad <= saldo){
        saldo -= cantidad;
        System.out.println("Retiro exitoso. Saldo actual: " + saldo);
        return true;
    } else {
        System.out.println("Fondos insuficientes o cantidad invalida.");
        return false;
    }
}
}