package defesas;

import java.util.Random;
public class DefesaEsquivaBloqueio extends Defesa {
    private int reducaoBloqueio;

    public DefesaEsquivaBloqueio(int reducaoBloqueio) {
        super("Esquiva-Bloqueio Híbrida", 0.3); 
        this.reducaoBloqueio = reducaoBloqueio;
    }

    @Override
    public int mitigarDano(int dano) {
        if (sucessoNaDefesa()) {
            Random rand = new Random();
            if (rand.nextBoolean()) { 
                System.out.println(" **!! ESQUIVA FANTÁSTICA! Dano completamente EVITADO. !!** ");
                return 0;
            } else {
                System.out.println(" --* BLOQUEIO PARCIAL HÍBRIDO! Redução de " + reducaoBloqueio + " de dano. *-- ");
                return Math.max(0, dano - reducaoBloqueio);
            }
        }
        return dano;
    }
}