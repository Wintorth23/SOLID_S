/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javaapplication39;

/**
 *
 * @author jepeh
 */
public class Pedido {
private String producto;
    private int cantidad;
    private double precioUnitario;

    public Pedido() {
    }

    public Pedido(String producto, int cantidad, double precioUnitario) {
        this.producto = producto;
        this.cantidad = cantidad;
        this.precioUnitario = precioUnitario;
    }

   
    public double calcularTotal() {
        return cantidad * precioUnitario;
    }

    public String getProducto() {
        return producto;}
    }   

