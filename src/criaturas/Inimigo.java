package criaturas;

import defesas.Defesa;

public class Inimigo extends Criatura {
    protected String fraseApresentacao;
    protected String fraseMorte;

    public Inimigo(String nome, int vida, int dano, Defesa defesa, String fraseApresentacao, String fraseMorte) {
        super(nome, vida, dano, defesa);
        this.fraseApresentacao = fraseApresentacao;
        this.fraseMorte = fraseMorte;
    }

    public String getFraseApresentacao() { return fraseApresentacao; }
    public String getFraseMorte() { return fraseMorte; }

    @Override
    public void atacar(Criatura alvo) {
        if (!estaViva()) return;
        System.out.println(this.nome + " investe com ferocidade!");
        super.atacar(alvo);
    }
}