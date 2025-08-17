/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entities;

import java.util.ArrayList;

/**
 *
 * @author EstudianteDAM202
 */
public class Ticket {
    private ArrayList<Producto> listaProductos;
    private double importeTotal;
    private String fechaYHora;
    private String canalDeVenta;
    private String atendidoPor;

    public Ticket() {
    }

    public Ticket(ArrayList<Producto> listaProductos, double importeTotal, String fechaYHora, String canalDeVenta, String atendidoPor) {
        this.listaProductos = listaProductos;
        this.importeTotal = importeTotal;
        this.fechaYHora = fechaYHora;
        this.canalDeVenta = canalDeVenta;
        this.atendidoPor = atendidoPor;
    }

    public ArrayList<Producto> getListaProductos() {
        return listaProductos;
    }

    public void setListaProductos(ArrayList<Producto> listaProductos) {
        this.listaProductos = listaProductos;
    }

    public double getImporteTotal() {
        return importeTotal;
    }

    public void setImporteTotal(double importeTotal) {
        this.importeTotal = importeTotal;
    }

    public String getFechaYHora() {
        return fechaYHora;
    }

    public void setFechaYHora(String fechaYHora) {
        this.fechaYHora = fechaYHora;
    }

    public String getCanalDeVenta() {
        return canalDeVenta;
    }

    public void setCanalDeVenta(String canalDeVenta) {
        this.canalDeVenta = canalDeVenta;
    }

    public String getAtendidoPor() {
        return atendidoPor;
    }

    public void setAtendidoPor(String atendidoPor) {
        this.atendidoPor = atendidoPor;
    }

    
}
