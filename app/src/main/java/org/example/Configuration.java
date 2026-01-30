package org.example;

import org.entities.Producto;
import java.util.List;
import java.util.ArrayList;

public class Configuration {

  // Lista de productos
  private List<Producto> cart;

  // Constructor
  private Configuration(){
    cart = new ArrayList<>();
    System.out.println("Constructor iniciado y ArrayList");
  }


  //Instancia
  public static volatile Configuration instance;
  public Producto producto;

  //Getter de la instancia
  public static Configuration getInstance() {
    if (instance == null) {
      // Bloque sincronizado para evitar múltiples instancias en multihilo
      synchronized (Configuration.class) {
        if (instance == null) {
          instance = new Configuration();
        }
      }
    }
    return instance;
  }


  public Producto setProducto(String nombre, float precio, int cantidad) {
    return producto = new Producto(precio, nombre, cantidad);
  }

  //Metodos de la clase
  public void addToCart(Producto p) {
    cart.add(p);
    producto = null;
    System.out.println("Producto añadido al carrito");
  }

  public List<Producto> getAllProducts(){
    return cart;
  }

  public Producto getProducto(int index){
    return cart.get(index);
  }

  public void editProduct(int index, Producto newProduct){
    cart.set(index, newProduct);
    System.out.println("Producto modificado");
  }

  public void removeProduct(int index){
    cart.remove(index);
    System.out.println("Producto eliminado");
  }
}
