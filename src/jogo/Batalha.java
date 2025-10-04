package jogo;
import java.util.Scanner;

import criaturas.Criatura;
import criaturas.Inimigo;
import criaturas.Jogador;

public class Batalha {
    private Jogador jogador;
    private Inimigo inimigo;
    private String vencedor;
    private static final Scanner scanner = new Scanner(System.in);

    public Batalha(Jogador jogador, Inimigo inimigo) {
        this.jogador = jogador;
        this.inimigo = inimigo;
        this.vencedor = "Nenhum";
    }
    
    public String getVencedor() {
        return vencedor;
    }

    public void iniciar() {
        System.out.println("\n=============================================");
        System.out.println("COMEÇA A BATALHA CONTRA: " + inimigo.getNome());
        System.out.println("  \"" + inimigo.getFraseApresentacao() + "\"");
        System.out.println("=============================================");

        while (jogador.estaViva() && inimigo.estaViva()) {
            System.out.println("\n----------------- SEU TURNO -----------------");
            System.out.println(">> VOCÊ: " + jogador.exibirBarraVida()); 
            System.out.println(">> INIMIGO: " + inimigo.exibirBarraVida());
            
            System.out.println("\nEscolha sua arma para atacar:");
            for (int i = 0; i < jogador.getArmas().size(); i++) {
                System.out.println((i + 1) + " - " + 
                                   jogador.getArmas().get(i).getNome() + 
                                   " [Munição: " + jogador.getArmas().get(i).statusMunição() + "]");
            }
            System.out.print("> ");

            int escolha;
            try {
                escolha = Integer.parseInt(scanner.nextLine());
            } catch (Exception e) {
                escolha = -1;
            }

            jogador.atacar(inimigo, escolha);

            if (inimigo.estaViva()) {
                System.out.println("\n*** " + inimigo.getNome() + " CONTRA-ATACA! ***");
                inimigo.atacar(jogador);
            }
        }
        
        if (jogador.estaViva()) {
            vencedor = jogador.getNome();
            System.out.println("\n*** VITÓRIA! *** " + inimigo.getFraseMorte());
            jogador.restaurarVida(); 
        } else {
            vencedor = inimigo.getNome();
            System.out.println("\n*** DERROTA! ***");
        }
    }
}