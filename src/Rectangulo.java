/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author USUARIO
 */
public class Rectangulo {
     private Punto esquinaIzq;
    private double lado1;
    private double lado2;

    public Rectangulo(Punto esquinaIzq, double lado1, double lado2) {
        this.esquinaIzq = esquinaIzq;
        this.lado1 = lado1;
        this.lado2 = lado2;
    }

    public void imprimir() {
        System.out.print("Esquina: ");
        esquinaIzq.imprimir();
        System.out.println("Lado #1: " + lado1 + " Lado #2: " + lado2);
    }
}
