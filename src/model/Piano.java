package model;

public class Piano extends Instrumento {
    private int numeroTeclas;

    public Piano(String nombre, String marca, int numeroTeclas) {
        super(nombre, marca);
        this.numeroTeclas = numeroTeclas;
    }

    public int getNumeroTeclas() {
        return numeroTeclas;
    }

    @Override
    public void tocar() {
        // TODO Auto-generated method stub
        System.out.println("El piano suena cuando tocas sus teclas.");
    }
}
