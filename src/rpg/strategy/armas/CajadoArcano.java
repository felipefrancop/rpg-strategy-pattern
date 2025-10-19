package rpg.strategy.armas;

import java.util.List;
import rpg.strategy.Arma;
import rpg.strategy.Batalha;
import rpg.strategy.Personagem;
import rpg.strategy.TipoDano;
import rpg.strategy.efeitos.QueimaduraEfeito;

public class CajadoArcano implements Arma {
    @Override
    public String getNome() { return "Cajado Arcano"; }

    @Override
    public int getDanoBase() { return 8; }

    @Override
    public int getCustoMana() { return 25; }

    @Override
    public boolean podeEquipar(Personagem personagem) {
        boolean classeOk = personagem instanceof rpg.strategy.personagens.Mago;
        boolean atributoOk = personagem.getInteligencia() >= 12;
        return classeOk && atributoOk;
    }

    @Override
    public void atacar(Personagem atacante, List<Personagem> alvos, Batalha batalha) {
        Personagem alvo = batalha.escolherAlvoVivoAleatorio(alvos);
        if (alvo == null) return;

        if (!atacante.possuiMana(getCustoMana())) {
            int dano = batalha.aplicarCriticoSeOcorrer(getDanoBase());
            int causado = alvo.receberDano(dano, TipoDano.ARCANO, batalha);
            batalha.log(atacante.getNome() + " usou magia fraca (sem mana) em " + alvo.getNome() + " causando " + causado);
            return;
        }

        atacante.consumirMana(getCustoMana());
        batalha.log(atacante.getNome() + " lançou Bola de Fogo!");
        int dano = batalha.aplicarCriticoSeOcorrer(getDanoBase());
        int causado = alvo.receberDano(dano, TipoDano.FOGO, batalha);
        batalha.log(" - " + alvo.getNome() + " sofreu " + causado);
        // Queimadura: 10 por 2 turnos
        alvo.aplicarEfeito(new QueimaduraEfeito(2, 10));
    }
}


