import main.model.personagem.Personagem;
import main.model.personagem.concreto.Arqueiro;
import main.model.personagem.concreto.Curandeira;
import main.model.personagem.concreto.Guerreira;
import main.model.personagem.concreto.Mago;

void main() {
    Guerreira guerreira = new Guerreira("Agnys", 0);
    guerreira.receberDado(20);
    guerreira.defender();
    System.out.println(guerreira.getVida());

    ArrayList<Personagem> equipe = new ArrayList();
    equipe.add(new Arqueiro("Robin"));
    equipe.add(new Mago("Merlin"));
    equipe.add(new Curandeira("Xena"));
    for (Personagem p : equipe) {
        p.atacar();
        // main.model.personagem.concreto.Guerreira é um personagem. main.model.personagem.concreto.Guerreira tem um escudo.
    }
}