package org.entities;

public class Producto {

  private float precio;
  private String nombre;
  private int cantidad;
  
  public Producto() {}

  public Producto(float precio, String nombre, int cantidad) {
    this.precio = precio;
    this.nombre = nombre;
    this.cantidad = cantidad;
  }

  public void setPrecio(float precio) {
    this.precio = precio;
  }

  public float getPrecio() {
    return precio;
  }

  public void setNombre(String nombre) {
    this.nombre = nombre;
  }

  public String getNombre() {
    return nombre;
  }

  public void setCantidad(int cantidad) {
    if (cantidad < 0) {
      System.out.println("La cantidad no puede ser menor a 0");
      return;
    }
    this.cantidad = cantidad;
  }

  public int getCantidad(){
    return cantidad;
  }

}
