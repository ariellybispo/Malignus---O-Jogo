package criaturas;

import defesas.Defesa;
import defesas.DefesaBloqueio; 
public class Criatura {
    protected String nome;
    protected int vida;
    protected int dano;
    protected int vidaMaxima;
    protected Defesa defesa; 

    public Criatura(String nome, int vida, int dano, Defesa defesa) {
        this.nome = nome;
        this.vida = vida;
        this.dano = dano;
        this.vidaMaxima = vida;
        this.defesa = defesa;
    }
    
    public Criatura(String nome, int vida, int dano) {
        this(nome, vida, dano, new DefesaBloqueio(0)); 
    }

    public String getNome() { return nome; }
    public int getVida() { return vida; }
    public int getVidaMaxima() { return vidaMaxima; } 
    public boolean estaViva() { return vida > 0; }
    public void restaurarVida() { this.vida = this.vidaMaxima; }

    public String exibirBarraVida() {
        int maxComprimento = 20;
        double porcentagemVida = (double) vida / vidaMaxima;
        int preenchido = (int) (porcentagemVida * maxComprimento);
        int vazio = maxComprimento - preenchido;

        String barra = "[";
        for (int i = 0; i < preenchido; i++) {
            barra += "#"; 
        }
        for (int i = 0; i < vazio; i++) {
            barra += "-"; 
        }
        barra += "] (" + vida + ")";
        return barra;
    }

    public void receberDano(int danoRecebido) {
        if (danoRecebido < 0) danoRecebido = 0;
        
        // Aplica a Defesa
        int danoFinal = defesa.mitigarDano(danoRecebido);

        if (danoFinal > 0) {
            System.out.print(" -> SOFRE " + danoFinal + " DE DANO! ");
            
            if (danoFinal > 15) { 
                System.out.println(" *** DANO CRÍTICO! *** (X_X)");
            } else if (danoFinal > 0) {
                System.out.println(" *** Dano Normal! *** (Ouch)");
            }
        }
        
        vida -= danoFinal;
        if (vida < 0) vida = 0;

        if (!estaViva()) {
            System.out.println(" -> " + this.nome + " foi derrotado :(");
        }
    }

    public void atacar(Criatura alvo) {
        if (!estaViva()) return;
        alvo.receberDano(this.dano);
    }
}