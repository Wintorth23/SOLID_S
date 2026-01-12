/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package javaapplication39;

/**
 *
 * @author jepeh
 */
public class SOLID_S {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic hereç
        Pedido miPedido = new Pedido("Laptop Gamer", 1, 1500.0);
        Mostrar factura = new Mostrar();
        
        factura.imprimirFactura(miPedido);
    }
    }
    

