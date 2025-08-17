/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entities;

/**
 *
 * @author EstudianteDAM202
 */
public class Producto {
    private String nombre;
    private int cantidad;
    private double precioUnitario;

    public Producto() {
    }

    public Producto(String nombre, int cantidad, double precioUnitario) {
        this.nombre = nombre;
        this.cantidad = cantidad;
        this.precioUnitario = precioUnitario;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public double getPrecioUnitario() {
        return precioUnitario;
    }

    public void setPrecioUnitario(double precioUnitario) {
        this.precioUnitario = precioUnitario;
    }

    @Override
    public String toString() {
        
        if(nombre.length()<=10){
            return String.format("%-52s %4d %10s", nombre, cantidad, String.format("%,20.2f", precioUnitario));
        }else if(nombre.length()<=18 && nombre.length()>10 ){
            return String.format("%-42s %4d %10s", nombre, cantidad, String.format("%,20.2f", precioUnitario));
        }else if (nombre.length()>18 && nombre.length()<24){
            return String.format("%-38s %4d %10s", nombre, cantidad, String.format("%,20.2f", precioUnitario));
        }else{
            return String.format("%-32s %4d %10s", nombre, cantidad, String.format("%,20.2f", precioUnitario));   
        }
    }

    
    
    
    
    
    
}
