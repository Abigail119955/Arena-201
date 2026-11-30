package main.model.personagem.concreto;
import main.model.personagem.Personagem;
import org.w3c.dom.ls.LSOutput;

public class Curandeia extends Personagem {

    Personagem p = new Curandeia("isis");
    public Curandeia(String nome) {
        super(nome);
    }
    public void atacar() {
        super.atacar();
        p.atacar(System.out.println("...e cura!"));
    }
}
