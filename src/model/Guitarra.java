package model;

public class Guitarra extends Instrumento {
    private int numeroCuerdas;

    public Guitarra(String nombre, String marca, int numeroCuerdas) {
        super(nombre, marca);
        this.numeroCuerdas = numeroCuerdas;
    }

    public int getNumeroCuerdas() {
        return numeroCuerdas;
    }

    @Override
    public void tocar() {
        System.out.println("La guitarra suena al tocar las cuerdas.");
    }
}
