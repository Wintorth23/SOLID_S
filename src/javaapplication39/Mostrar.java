package javaapplication39;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author jepeh
 */
public class Mostrar {
    public void imprimirFactura(Pedido pedido) {
        System.out.println("--- FACTURA ---");
        System.out.println("Producto: " + pedido.getProducto());
        System.out.println("Total: $" + pedido.calcularTotal());
        System.out.println("---------------");
    }
}
