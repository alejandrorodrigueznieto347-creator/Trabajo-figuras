/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author USUARIO
 */
public class Main {
     public static void main(String[] args) {
        Punto p1 = new Punto(2, 3);
        Punto p2 = new Punto(5, 7);

        Linea linea = new Linea(p1, p2);
        Circulo circulo = new Circulo(new Punto(1, 1), 4.5);
        Rectangulo rect = new Rectangulo(new Punto(0, 0), 6, 8);
        Cuadrado cuad = new Cuadrado(new Punto(4, 4), 5);
        Punto3D p3d = new Punto3D(2, 3, 6);

        System.out.println("=== Pruebas ===");
        p1.imprimir();
        linea.imprimir();
        circulo.imprimir();
        rect.imprimir();
        cuad.imprimir();
        p3d.imprimir();
    }
}
