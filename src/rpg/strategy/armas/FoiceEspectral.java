package rpg.strategy.armas;

import java.util.List;
import rpg.strategy.Arma;
import rpg.strategy.Batalha;
import rpg.strategy.Personagem;
import rpg.strategy.TipoDano;

public class FoiceEspectral implements Arma {
    @Override
    public String getNome() { return "Foice Espectral"; }

    @Override
    public int getDanoBase() { return 14; }

    @Override
    public int getCustoMana() { return 10; }

    @Override
    public boolean podeEquipar(Personagem personagem) {
        // Pode ser equipada por qualquer classe com atributo relevante mediano
        return personagem.getInteligencia() >= 7 || personagem.getForca() >= 7 || personagem.getDestreza() >= 7;
    }

    @Override
    public void atacar(Personagem atacante, List<Personagem> alvos, Batalha batalha) {
        Personagem alvo = batalha.escolherAlvoVivoAleatorio(alvos);
        if (alvo == null) return;

        int dano = batalha.aplicarCriticoSeOcorrer(getDanoBase());
        int causado = alvo.receberDano(dano, TipoDano.ARCANO, batalha);
        batalha.log(atacante.getNome() + " ceifou " + alvo.getNome() + " causando " + causado);

        // Roubo de vida: cura metade do dano causado
        int cura = Math.max(0, causado / 2);
        if (cura > 0) {
            atacante.curar(cura);
            batalha.log(atacante.getNome() + " se curou em " + cura + " pela Foice Espectral");
        }
        if (atacante.possuiMana(getCustoMana())) atacante.consumirMana(getCustoMana());
    }
}


