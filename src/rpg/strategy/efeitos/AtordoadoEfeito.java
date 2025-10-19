package rpg.strategy.efeitos;

import rpg.strategy.Batalha;
import rpg.strategy.EfeitoStatus;
import rpg.strategy.Personagem;

public class AtordoadoEfeito implements EfeitoStatus {
    private int turnosRestantes;

    public AtordoadoEfeito(int turnos) {
        this.turnosRestantes = Math.max(0, turnos);
    }

    @Override
    public String getNome() {
        return "Atordoado";
    }

    @Override
    public void aoIniciarTurno(Personagem dono, Batalha batalha) {
        if (turnosRestantes <= 0) return;
        dono.definirPerderTurnoAtual(true);
        batalha.log(dono.getNome() + " esta atordoado e perdera o turno!");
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


