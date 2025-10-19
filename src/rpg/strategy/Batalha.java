package rpg.strategy;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

public class Batalha {
    private final Random random = new Random();
    private final List<String> logs = new ArrayList<>();

    private double chanceCritico = 0.1; // 10%
    private double multiplicadorCritico = 2.0; // x2

    public boolean chance(double prob) {
        return random.nextDouble() < prob;
    }

    public int aplicarCriticoSeOcorrer(int danoBase) {
        if (danoBase <= 0) return 0;
        if (chance(chanceCritico)) {
            log("CRITICO!");
            return (int) Math.round(danoBase * multiplicadorCritico);
        }
        return danoBase;
    }

    public void setCritico(double chance, double multiplicador) {
        if (chance < 0 || multiplicador < 1.0) return;
        this.chanceCritico = chance;
        this.multiplicadorCritico = multiplicador;
    }

    public boolean isDesprevenido(Personagem alvo) {
        // Considera desprevenido se estiver atordoado no turno ou com pequena chance aleatoria
        return alvo.devePerderTurnoAtual() || chance(0.20);
    }

    public void log(String mensagem) {
        logs.add(mensagem);
        System.out.println(mensagem);
    }

    public List<String> getLogs() {
        return Collections.unmodifiableList(logs);
    }

    public Personagem escolherAlvoVivoAleatorio(List<Personagem> candidatos) {
        List<Personagem> vivos = new ArrayList<>();
        for (Personagem p : candidatos) {
            if (p.estaVivo()) vivos.add(p);
        }
        if (vivos.isEmpty()) return null;
        return vivos.get(random.nextInt(vivos.size()));
    }

    public boolean todosMortos(List<Personagem> grupo) {
        for (Personagem p : grupo) {
            if (p.estaVivo()) return false;
        }
        return true;
    }

    public void executarTurnoGrupo(List<Personagem> atacanteGrupo, List<Personagem> alvoGrupo) {
        for (Personagem atacante : new ArrayList<>(atacanteGrupo)) {
            if (!atacante.estaVivo()) continue;
            atacante.aoIniciarTurno(this);
            if (!atacante.estaVivo()) continue;
            atacante.agir(alvoGrupo, this);
            atacante.aoFinalizarTurno(this);
        }
    }

    public ResultadoBatalha rodarAteFim(List<Personagem> grupoA, List<Personagem> grupoB, int maxTurnos) {
        int turno = 1;
        while (turno <= maxTurnos && !todosMortos(grupoA) && !todosMortos(grupoB)) {
            log("--- Turno " + turno + " ---");
            executarTurnoGrupo(grupoA, grupoB);
            if (todosMortos(grupoB)) break;
            executarTurnoGrupo(grupoB, grupoA);
            turno++;
        }

        if (todosMortos(grupoA) && todosMortos(grupoB)) {
            return ResultadoBatalha.EMPATE;
        } else if (todosMortos(grupoA)) {
            return ResultadoBatalha.GRUPO_B_VENCEU;
        } else if (todosMortos(grupoB)) {
            return ResultadoBatalha.GRUPO_A_VENCEU;
        } else {
            return ResultadoBatalha.NAO_CONCLUIDA;
        }
    }

    public enum ResultadoBatalha { GRUPO_A_VENCEU, GRUPO_B_VENCEU, EMPATE, NAO_CONCLUIDA }
}


