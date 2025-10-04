package defesas;

public abstract class Defesa {
    private String nome;
    private double chance; 
    
    public Defesa(String nome, double chance) {
        this.nome = nome;
        this.chance = chance;
    }

    public String getNome() { return nome; }

    /**
      @param dano
      @return
     */
    public abstract int mitigarDano(int dano);
    
    protected boolean sucessoNaDefesa() {
        return Math.random() < chance;
    }
}