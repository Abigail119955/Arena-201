import main.model.personagem.concreto.Curandeia;
import main.model.personagem.concreto.Guerreira;

void main(){
    Guerreira guerreira = new Guerreira("Agnys", 0);
    guerreira.receberDado(20);
    guerreira.defender();
    System.out.println(guerreira.vida);

    List<Personagem> equipe = List.of(
            new Arqueiro("Robin"),
            new Mago("Merlin"),
            new Curandeia("Xena")
    );
    for (Personagem p : equipe) {
        p.atacar()
    // main.model.personagem.concreto.Guerreira é um personagem. main.model.personagem.concreto.Guerreira tem um escudo.
}