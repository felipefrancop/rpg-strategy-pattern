package rpg.strategy.armas;

import java.util.List;
import rpg.strategy.Arma;
import rpg.strategy.Batalha;
import rpg.strategy.Personagem;
import rpg.strategy.TipoDano;
import rpg.strategy.efeitos.AtordoadoEfeito;

public class MachadoGuerra implements Arma {
    @Override
    public String getNome() { return "Machado de Guerra"; }

    @Override
    public int getDanoBase() { return 18; }

    @Override
    public int getCustoMana() { return 5; }

    @Override
    public boolean podeEquipar(Personagem personagem) {
        boolean classeOk = personagem instanceof rpg.strategy.personagens.Guerreiro;
        boolean atributoOk = personagem.getForca() >= 15;
        return classeOk && atributoOk;
    }

    @Override
    public void atacar(Personagem atacante, List<Personagem> alvos, Batalha batalha) {
        Personagem alvo = batalha.escolherAlvoVivoAleatorio(alvos);
        if (alvo == null) return;

        if (!atacante.possuiMana(getCustoMana())) {
            int dano = batalha.aplicarCriticoSeOcorrer(getDanoBase());
            int causado = alvo.receberDano(dano, TipoDano.FISICO, batalha);
            batalha.log(atacante.getNome() + " golpeou com Machado (sem mana para Golpe Esmagador) causando " + causado);
            return;
        }

        atacante.consumirMana(getCustoMana());
        int dano = batalha.aplicarCriticoSeOcorrer(getDanoBase());
        int causado = alvo.receberDano(dano, TipoDano.FISICO, batalha);
        batalha.log(atacante.getNome() + " usou Golpe Esmagador em " + alvo.getNome() + " causando " + causado);
        if (batalha.chance(0.25)) {
            alvo.aplicarEfeito(new AtordoadoEfeito(1));
            batalha.log(alvo.getNome() + " foi atordoado!");
        }
    }
}


