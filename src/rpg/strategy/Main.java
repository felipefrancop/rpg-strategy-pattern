package rpg.strategy;

import java.util.Arrays;
import java.util.List;

import rpg.strategy.armas.AdagaSombria;
import rpg.strategy.armas.ArcoElfico;
import rpg.strategy.armas.CajadoArcano;
import rpg.strategy.armas.EspadaLonga;
import rpg.strategy.armas.FoiceEspectral;
import rpg.strategy.armas.MachadoGuerra;
import rpg.strategy.personagens.Arqueiro;
import rpg.strategy.personagens.Guerreiro;
import rpg.strategy.personagens.Mago;
import rpg.strategy.personagens.Paladino;

public class Main {
    public static void main(String[] args) {
        Batalha batalha = new Batalha();
        batalha.setCritico(0.15, 2.0); // 15% critico

        Guerreiro grom = new Guerreiro("Grom");
        Arqueiro lyna = new Arqueiro("Lyna");
        Mago merlin = new Mago("Merlin");
        Paladino uther = new Paladino("Uther");

        // Equipar armas
        grom.equipar(new EspadaLonga());
        lyna.equipar(new ArcoElfico());
        merlin.equipar(new CajadoArcano());
        uther.equipar(new FoiceEspectral());

        List<Personagem> grupoA = Arrays.asList(grom, lyna);
        List<Personagem> grupoB = Arrays.asList(merlin, uther);

        // Demonstra troca de arma no meio da batalha
        // apos alguns logs no turno 2, trocaremos a arma do Guerreiro para Machado de Guerra

        Batalha.ResultadoBatalha resultado = batalha.rodarAteFim(grupoA, grupoB, 2);
        System.out.println("Resultado parcial: " + resultado);

        grom.equipar(new MachadoGuerra());
        lyna.equipar(new AdagaSombria()); // Arqueiro pode adaga

        resultado = batalha.rodarAteFim(grupoA, grupoB, 10);
        System.out.println("Resultado final: " + resultado);
    }
}


