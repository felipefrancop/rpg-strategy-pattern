package rpg.strategy.armas;

import java.util.List;
import rpg.strategy.Arma;
import rpg.strategy.Batalha;
import rpg.strategy.Personagem;
import rpg.strategy.TipoDano;
import rpg.strategy.efeitos.SangramentoEfeito;

public class EspadaLonga implements Arma {
    @Override
    public String getNome() { return "Espada Longa"; }

    @Override
    public int getDanoBase() { return 15; }

    @Override
    public int getCustoMana() { return 0; }

    @Override
    public boolean podeEquipar(Personagem personagem) {
        boolean classeOk = personagem instanceof rpg.strategy.personagens.Guerreiro;
        boolean atributoOk = personagem.getForca() >= 10;
        return classeOk && atributoOk;
    }

    @Override
    public void atacar(Personagem atacante, List<Personagem> alvos, Batalha batalha) {
        Personagem alvo = batalha.escolherAlvoVivoAleatorio(alvos);
        if (alvo == null) return;

        int dano = batalha.aplicarCriticoSeOcorrer(getDanoBase());
        int causado = alvo.receberDano(dano, TipoDano.FISICO, batalha);
        batalha.log(atacante.getNome() + " golpeou com Espada Longa " + alvo.getNome() + " causando " + causado);

        // 30% de chance de sangramento: 5 por 3 turnos
        if (batalha.chance(0.30)) {
            alvo.aplicarEfeito(new SangramentoEfeito(3, 5));
            batalha.log(alvo.getNome() + " sofreu Corte Profundo (sangramento)");
        }
    }
}


