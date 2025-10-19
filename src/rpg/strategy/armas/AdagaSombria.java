package rpg.strategy.armas;

import java.util.List;
import rpg.strategy.Arma;
import rpg.strategy.Batalha;
import rpg.strategy.Personagem;
import rpg.strategy.TipoDano;

public class AdagaSombria implements Arma {
    @Override
    public String getNome() { return "Adaga Sombria"; }

    @Override
    public int getDanoBase() { return 10; }

    @Override
    public int getCustoMana() { return 10; }

    @Override
    public boolean podeEquipar(Personagem personagem) {
        boolean classeOk = personagem instanceof rpg.strategy.personagens.Arqueiro
                || personagem instanceof rpg.strategy.personagens.Mago;
        boolean atributoOk = personagem.getDestreza() >= 12;
        return classeOk && atributoOk;
    }

    @Override
    public void atacar(Personagem atacante, List<Personagem> alvos, Batalha batalha) {
        Personagem alvo = batalha.escolherAlvoVivoAleatorio(alvos);
        if (alvo == null) return;

        int dano = getDanoBase();
        if (batalha.isDesprevenido(alvo)) {
            dano *= 3; // Ataque Furtivo
            batalha.log("Ataque Furtivo!");
        } else {
            dano = batalha.aplicarCriticoSeOcorrer(dano);
        }

        if (atacante.possuiMana(getCustoMana())) {
            atacante.consumirMana(getCustoMana());
        }

        int causado = alvo.receberDano(dano, TipoDano.FISICO, batalha);
        batalha.log(atacante.getNome() + " apunhalou com Adaga Sombria " + alvo.getNome() + " causando " + causado);
    }
}


