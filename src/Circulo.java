/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author USUARIO
 */
public class Circulo {
      private Punto esquinaIzq;
    private double radio;

    public Circulo(Punto esquinaIzq, double radio) {
        this.esquinaIzq = esquinaIzq;
        this.radio = radio;
    }

    public void imprimir() {
        System.out.print("Esquina: ");
        esquinaIzq.imprimir();
        System.out.println("Radio: " + radio);
    }
}
