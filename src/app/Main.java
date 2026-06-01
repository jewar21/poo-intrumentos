package app;

import model.Instrumento;
import model.Guitarra;
import model.Piano;

public class Main {
    public static void main(String[] args) {
        Guitarra guitarra = new Guitarra("Guitarra electrica", "Fender", 6);

        guitarra.mostrarInfo();
        guitarra.tocar();

        System.out.println("------POLIMORFISMO------");

        Instrumento instrumento1 = new Guitarra("Guitarra acustica", "Taylor", 6);
        Instrumento instrumento2 = new Piano("Piano digital", "Casio", 61);

        instrumento1.tocar();
        instrumento2.tocar();

        System.out.println("------Lista Polimórfica------");

        Instrumento[] banda = {
            new Guitarra("Guitarra clásica", "Yamaha", 6),
            new Piano("Teclado", "Roland", 76)
        };

        for (Instrumento instrumento : banda) {
            instrumento.mostrarInfo();
            instrumento.tocar();
        }

    }
}
