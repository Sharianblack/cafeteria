package model;

import java.util.Date;

public class Producto {
    private int id;
    private String nombre;
    private double precio;
    private int idCategoria; // Relación con la tabla categorías
    private Date fechaElaboracion;
    private boolean estado;

    public Producto() {}

    public Producto(int id, String nombre, double precio, int idCategoria, Date fechaElaboracion, boolean estado) {
        this.id = id;
        this.nombre = nombre;
        this.precio = precio;
        this.idCategoria = idCategoria;
        this.fechaElaboracion = fechaElaboracion;
        this.estado = estado;
    }

    // Getters y Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public double getPrecio() { return precio; }
    public void setPrecio(double precio) { this.precio = precio; }

    public int getIdCategoria() { return idCategoria; }
    public void setIdCategoria(int idCategoria) { this.idCategoria = idCategoria; }

    public Date getFechaElaboracion() { return fechaElaboracion; }
    public void setFechaElaboracion(Date fechaElaboracion) { this.fechaElaboracion = fechaElaboracion; }

    public boolean isEstado() { return estado; }
    public void setEstado(boolean estado) { this.estado = estado; }
}