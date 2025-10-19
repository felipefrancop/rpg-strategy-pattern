package rpg.strategy;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

import rpg.strategy.personagens.Arqueiro;
import rpg.strategy.personagens.Guerreiro;
import rpg.strategy.personagens.Mago;

public abstract class Personagem {
    private final String nome;

    private final int forca;
    private final int destreza;
    private final int inteligencia;

    private final int vidaMaxima;
    private int vidaAtual;

    private final int manaMaxima;
    private int manaAtual;

    private Arma armaAtual;
    private final List<EfeitoStatus> efeitosAtivos = new ArrayList<>();

    private boolean perderTurnoAtual; // setado por atordoamento

    protected Personagem(String nome, int forca, int destreza, int inteligencia, int vidaMaxima, int manaMaxima) {
        this.nome = Objects.requireNonNull(nome);
        this.forca = forca;
        this.destreza = destreza;
        this.inteligencia = inteligencia;
        this.vidaMaxima = vidaMaxima;
        this.vidaAtual = vidaMaxima;
        this.manaMaxima = manaMaxima;
        this.manaAtual = manaMaxima;
    }

    public String getNome() {
        return nome;
    }

    public int getForca() {
        return forca;
    }

    public int getDestreza() {
        return destreza;
    }

    public int getInteligencia() {
        return inteligencia;
    }

    public int getVidaAtual() {
        return vidaAtual;
    }

    public int getVidaMaxima() {
        return vidaMaxima;
    }

    public int getManaAtual() {
        return manaAtual;
    }

    public int getManaMaxima() {
        return manaMaxima;
    }

    public Arma getArmaAtual() {
        return armaAtual;
    }

    public boolean estaVivo() {
        return vidaAtual > 0;
    }

    public boolean equipar(Arma arma) {
        if (arma == null) return false;
        if (!arma.podeEquipar(this)) return false;
        this.armaAtual = arma;
        return true;
    }

    public void aplicarEfeito(EfeitoStatus efeito) {
        if (efeito == null) return;
        this.efeitosAtivos.add(efeito);
    }

    public void definirPerderTurnoAtual(boolean perder) {
        this.perderTurnoAtual = perder;
    }

    public boolean devePerderTurnoAtual() {
        return perderTurnoAtual;
    }

    public void consumirMana(int quantidade) {
        manaAtual = Math.max(0, manaAtual - Math.max(0, quantidade));
    }

    public boolean possuiMana(int quantidade) {
        return manaAtual >= quantidade;
    }

    public void curar(int quantidade) {
        if (quantidade <= 0) return;
        vidaAtual = Math.min(vidaMaxima, vidaAtual + quantidade);
    }

    public int receberDano(int bruto, TipoDano tipo, Batalha batalha) {
        if (bruto <= 0) return 0;

        // Passiva de Arqueiro: 25% de esquiva
        if (this instanceof Arqueiro) {
            if (batalha.chance(0.25)) {
                batalha.log(getNome() + " esquivou do ataque!");
                return 0;
            }
        }

        int dano = bruto;

        // Passiva de Guerreiro: Pele Dura (reduz 20% do dano recebido)
        if (this instanceof Guerreiro) {
            dano = (int) Math.round(dano * 0.8);
        }

        vidaAtual = Math.max(0, vidaAtual - dano);
        return dano;
    }

    public void aoIniciarTurno(Batalha batalha) {
        perderTurnoAtual = false; // reset a cada turno; efeitos podem setar novamente

        // Passiva de Mago: +10 mana por turno
        if (this instanceof Mago) {
            int antes = manaAtual;
            manaAtual = Math.min(manaMaxima, manaAtual + 10);
            if (manaAtual > antes) {
                batalha.log(getNome() + " regenerou mana (" + (manaAtual - antes) + ")");
            }
        }

        // Aplicar efeitos no início do turno
        for (EfeitoStatus efeito : new ArrayList<>(efeitosAtivos)) {
            efeito.aoIniciarTurno(this, batalha);
        }

        // Limpar efeitos expirados
        limparEfeitosExpirados();
    }

    public void aoFinalizarTurno(Batalha batalha) {
        for (EfeitoStatus efeito : new ArrayList<>(efeitosAtivos)) {
            efeito.aoFinalizarTurno(this, batalha);
        }
        limparEfeitosExpirados();
    }

    private void limparEfeitosExpirados() {
        Iterator<EfeitoStatus> it = efeitosAtivos.iterator();
        while (it.hasNext()) {
            if (it.next().expirou()) {
                it.remove();
            }
        }
    }

    public void agir(List<Personagem> inimigos, Batalha batalha) {
        if (!estaVivo()) return;

        if (devePerderTurnoAtual()) {
            batalha.log(getNome() + " esta atordoado e perdeu o turno!");
            return;
        }

        if (armaAtual != null) {
            armaAtual.atacar(this, inimigos, batalha);
        } else {
            // ataque desarmado simples
            Personagem alvo = batalha.escolherAlvoVivoAleatorio(inimigos);
            if (alvo == null) return;
            int dano = Math.max(1, (int) Math.round(getForca() * 0.5));
            // critico simples 10%
            if (batalha.chance(0.10)) {
                dano *= 2;
                batalha.log("CRITICO! Ataque desarmado em dobro");
            }
            int causado = alvo.receberDano(dano, TipoDano.FISICO, batalha);
            batalha.log(getNome() + " golpeou desarmado " + alvo.getNome() + " por " + causado + " de dano");
        }
    }
}


