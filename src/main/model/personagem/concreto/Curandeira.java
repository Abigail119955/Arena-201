package main.model.personagem.concreto;
import main.model.personagem.Personagem;

public class Curandeira extends Personagem {

    Personagem p = new Curandeira("isis");
    public Curandeira(String nome) {
        super(nome);
    }
    public void atacar() {
        p.atacar();
        System.out.println("...e cura!");
    }
}
