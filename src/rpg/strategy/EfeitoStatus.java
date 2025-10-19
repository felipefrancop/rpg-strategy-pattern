package rpg.strategy;

public interface EfeitoStatus {
    String getNome();

    void aoIniciarTurno(Personagem dono, Batalha batalha);

    void aoFinalizarTurno(Personagem dono, Batalha batalha);

    boolean expirou();
}


