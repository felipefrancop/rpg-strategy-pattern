package rpg.strategy.armas;

import java.util.List;
import rpg.strategy.Arma;
import rpg.strategy.Batalha;
import rpg.strategy.Personagem;
import rpg.strategy.TipoDano;

public class ArcoElfico implements Arma {
    @Override
    public String getNome() { return "Arco Elfico"; }

    @Override
    public int getDanoBase() { return 12; }

    @Override
    public int getCustoMana() { return 15; }

    @Override
    public boolean podeEquipar(Personagem personagem) {
        boolean classeOk = personagem instanceof rpg.strategy.personagens.Arqueiro;
        boolean atributoOk = personagem.getDestreza() >= 8;
        return classeOk && atributoOk;
    }

    @Override
    public void atacar(Personagem atacante, List<Personagem> alvos, Batalha batalha) {
        if (!atacante.possuiMana(getCustoMana())) {
            // Sem mana: ataque simples em um alvo
            Personagem alvo = batalha.escolherAlvoVivoAleatorio(alvos);
            if (alvo == null) return;
            int dano = batalha.aplicarCriticoSeOcorrer(getDanoBase());
            int causado = alvo.receberDano(dano, TipoDano.FISICO, batalha);
            batalha.log(atacante.getNome() + " atirou sem Chuva de Flechas por falta de mana em " + alvo.getNome() + " causando " + causado);
            return;
        }

        atacante.consumirMana(getCustoMana());
        batalha.log(atacante.getNome() + " usou Chuva de Flechas (area)");
        for (Personagem alvo : alvos) {
            if (!alvo.estaVivo()) continue;
            int dano = batalha.aplicarCriticoSeOcorrer(getDanoBase());
            int causado = alvo.receberDano(dano, TipoDano.FISICO, batalha);
            batalha.log(" - " + alvo.getNome() + " sofreu " + causado);
        }
    }
}


