package com.poligran.project;

/**
 * Producto con id, nombre y precio por unidad.
 */
public class Product {
    private final String id;
    private final String name;
    private final double price;

    /**
     * Constructor.
     * @param id identificador del producto
     * @param name nombre del producto
     * @param price precio unitario (>= 0)
     */
    public Product(String id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public double getPrice() { return price; }
}
