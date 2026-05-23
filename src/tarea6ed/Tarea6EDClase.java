/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package tarea6ed;

/**
 *
 * @author mjlg8
 */
public class Tarea6EDClase {

   
    public void aplicarDescuento(double precioProducto, int numProductos) {

        double totalFinal;

        if(numProductos > 3)
            precioProducto -= Descuento;

        if (numProductos != 0) {

            totalFinal = precioProducto * 0.8;

            mostrarResultado(totalFinal);

        } else {

            totalFinal = precioProducto * 0.95;

            mostrarResultado(totalFinal);
        }
   }
    private static final int Descuento = 5;

    private void mostrarResultado(double totalFinal) {
        System.out.println("El total a pagar es:" + totalFinal);
        System.out.println("Enviado");
    }

}