package model;

public abstract class Instrumento {
    private String nombre;
    private String marca;

    // constructor
    public Instrumento(String nombre, String marca) {
        this.nombre = nombre;
        this.marca = marca;
    }

    // Encapsulación
    public String getNombre() {
        return nombre;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        if (marca == null || marca.isBlank()) {
            throw new IllegalArgumentException("La marca no puede estar vacia.");
        }
        this.marca = marca;
    }

    public abstract void tocar();

    public void mostrarInfo() {
        System.out.println("Instrumento: " + nombre + " | marca: " + marca);
    }
}
