package jogo; 

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import criaturas.Inimigo;
import criaturas.Jogador; 
import inimigos_especificos.EspectroDaSombra;
import inimigos_especificos.GoblinTrapaceiro;
import inimigos_especificos.Malignus;
import jogo.Batalha; 
import armas.Arma;
import armas.ArmaCurtaDistancia;
import armas.ArmaLongaDistancia;


public class Jogo {
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        printIntro();

        String nomeJogador = escolherNome();
        List<Arma> armasJogador = escolherArmas();
        
        Jogador jogador = new Jogador(nomeJogador, armasJogador);

    List<Inimigo> inimigos = new ArrayList<>(); 
    inimigos.add(new GoblinTrapaceiro());    
    inimigos.add(new EspectroDaSombra());  
    inimigos.add(new Malignus());         
        
        List<Batalha> historicoBatalhas = new ArrayList<>();
        
        for (int i = 0; i < inimigos.size(); i++) {
            if (!jogador.estaViva()) break;

            Inimigo inimigoAtual = inimigos.get(i);
            
            System.out.println("\n-----------------------------------------------------");
            System.out.println("INICIANDO PARTIDA " + (i + 1) + " DE " + inimigos.size());
            System.out.println("-----------------------------------------------------");

            Batalha batalha = new Batalha(jogador, inimigoAtual);
            batalha.iniciar();
            historicoBatalhas.add(batalha);
        }

        imprimirResultadosFinais(jogador, historicoBatalhas);
        scanner.close();
    }
    
private static String escolherNome() {
    System.out.print("Escolha o nome do seu Herói: ");
    String nome = scanner.nextLine();
    if (nome == null || nome.trim().isEmpty()) { 
        return "Herói Sem Nome"; 
    }
    return nome;
} 

      private static List<Arma> escolherArmas() {
        List<Arma> armas = new ArrayList<>();

        System.out.println("\nEscolha sua arma de Curta Distância:");
        System.out.println("1 - Faca (Dano 20)");
        System.out.println("2 - Espada (Dano 25)");
        System.out.print("> ");
        String escolhaCurta = scanner.nextLine();
        armas.add(escolhaCurta.equals("2") ? new ArmaCurtaDistancia("Espada", 25) : new ArmaCurtaDistancia("Faca", 20));

        System.out.println("\nEscolha sua arma de Longa Distância:");
        System.out.println("1 - Pistola (Dano 10, Munição 6)");
        System.out.println("2 - Arco (Dano 15, Munição 5)");
        System.out.print("> ");
        String escolhaLonga = scanner.nextLine();
        armas.add(escolhaLonga.equals("2") ? 
                  new ArmaLongaDistancia("Arco", 15, 5, "SWISH! Flecha dispara!") : 
                  new ArmaLongaDistancia("Pistola", 10, 6, "PUM! Munição voando!"));

        return armas;
    }

    private static void imprimirResultadosFinais(Jogador jogador, List<Batalha> historico) {
        System.out.println("\n================ RESULTADOS FINAIS ================");
        
        for (int i = 0; i < historico.size(); i++) {
            Batalha b = historico.get(i);
            String resultado = b.getVencedor().equals(jogador.getNome()) ? "VITÓRIA" : "DERROTA";
            System.out.println("Partida " + (i + 1) + ": " + resultado + " (Vencedor: " + b.getVencedor() + ")");
        }
        
        System.out.println("-------------------------------------------------");
        if (jogador.estaViva() && historico.size() == 3) {
            System.out.println(" * * * * * CAMPEÃO! Você derrotou todos os inimigos! * * * * *");
        } else {
            System.out.println(" * * * * * FIM DE JOGO! * * * * *");
        }
    }

    private static void printIntro() {
        System.out.println("======================================");
        System.out.println("         MUNDO SOMBRIO DE MALIGNUS ");
        System.out.println("======================================\n");
    }
}