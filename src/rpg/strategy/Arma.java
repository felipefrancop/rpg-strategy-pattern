package rpg.strategy;

import java.util.List;

public interface Arma {
    String getNome();

    int getDanoBase();

    int getCustoMana();

    boolean podeEquipar(Personagem personagem);

    void atacar(Personagem atacante, List<Personagem> alvos, Batalha batalha);
}


