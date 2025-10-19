package rpg.strategy.efeitos;

import rpg.strategy.Batalha;
import rpg.strategy.EfeitoStatus;
import rpg.strategy.Personagem;
import rpg.strategy.TipoDano;

public class SangramentoEfeito implements EfeitoStatus {
    private int turnosRestantes;
    private final int danoPorTurno;

    public SangramentoEfeito(int turnos, int danoPorTurno) {
        this.turnosRestantes = Math.max(0, turnos);
        this.danoPorTurno = Math.max(0, danoPorTurno);
    }

    @Override
    public String getNome() {
        return "Sangramento";
    }

    @Override
    public void aoIniciarTurno(Personagem dono, Batalha batalha) {
        if (turnosRestantes <= 0) return;
        int causado = dono.receberDano(danoPorTurno, TipoDano.SANGRAMENTO, batalha);
        batalha.log(dono.getNome() + " sofre " + causado + " de sangramento");
        turnosRestantes--;
    }

    @Override
    public void aoFinalizarTurno(Personagem dono, Batalha batalha) {
        // nada
    }

    @Override
    public boolean expirou() {
        return turnosRestantes <= 0;
    }
}


