package defesas;

public class DefesaBloqueio extends Defesa {
    private int reducaoDano;

    public DefesaBloqueio(int reducaoDano) {
        super("Bloqueio Simples", 0.4);
        this.reducaoDano = reducaoDano;
    }

    @Override
    public int mitigarDano(int dano) {
        if (sucessoNaDefesa()) {
            System.out.println(" --* BLOQUEIO BEM-SUCEDIDO! Redução de " + reducaoDano + " de dano. *-- ");
            return Math.max(0, dano - reducaoDano); 
        }
        return dano;
    }
}