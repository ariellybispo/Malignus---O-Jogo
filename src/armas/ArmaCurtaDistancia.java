package armas;

import armas.Arma;
import criaturas.Criatura;

public class ArmaCurtaDistancia extends Arma {
    public ArmaCurtaDistancia(String nome, int danoBase) {
        super(nome, danoBase);
    }

    @Override
    public int atacar(Criatura alvo) {
        System.out.println(" *** SLASHHH! Golpe com a " + this.nome + "! ***");
        System.out.println("  \\ \\__/");
        System.out.println("   \\ /");
        alvo.receberDano(danoBase);
        return danoBase;
    }
    
    @Override
    public String statusMunição() {
        return "Infinito";
    }
}