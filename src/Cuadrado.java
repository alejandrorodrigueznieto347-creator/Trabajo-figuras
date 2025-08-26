/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author USUARIO
 */
public class Cuadrado {
       private Punto esquinaIzq;
    private double lado;

    public Cuadrado(Punto esquinaIzq, double lado) {
        this.esquinaIzq = esquinaIzq;
        this.lado = lado;
    }

    public void imprimir() {
        System.out.print("Esquina: ");
        esquinaIzq.imprimir();
        System.out.println("Lado: " + lado);
    }
}
