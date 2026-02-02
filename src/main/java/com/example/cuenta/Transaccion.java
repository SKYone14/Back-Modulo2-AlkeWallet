package com.example.cuenta;
import java.util.Scanner;

public class Transaccion {
    protected  double montoCLP;
    protected final double divisaUSD = 800.0;
    protected final double divisaEUR = 900.0;
    

public double  convertirdolar () {
    Scanner scanner = new Scanner(System.in);
    System.out.println("ingrese el monto en CLP a convertir a USD: ");
    this.montoCLP = scanner.nextDouble();
    double montoUSD = montoCLP / divisaUSD;
    System.out.println("El monto en USD es: " + montoUSD);
    return montoUSD;
}

public double  convertireuro () {
    Scanner scanner = new Scanner(System.in);
    System.out.println("ingrese el monto en CLP a convertir a EUR: ");
    this.montoCLP = scanner.nextDouble();
    double montoEUR = montoCLP / divisaEUR;
    System.out.println("El monto en EUR es: " + montoEUR);
    return montoEUR;
}
}
