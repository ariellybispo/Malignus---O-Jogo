package armas;

import armas.Arma;
import criaturas.Criatura;

public class ArmaLongaDistancia extends Arma {
    private int municao;
    private String somAtaque;

    public ArmaLongaDistancia(String nome, int danoBase, int municaoInicial, String somAtaque) {
        super(nome, danoBase);
        this.municao = municaoInicial;
        this.somAtaque = somAtaque;
    }

    @Override
    public int atacar(Criatura alvo) {
        if (municao > 0) {
            municao--;
            System.out.println(" *** " + somAtaque + "! *** ");
            System.out.println(" --------------------->");
            alvo.receberDano(danoBase);
            System.out.println(" * " + this.nome + " restante: " + municao);
            return danoBase;
        } else {
            System.out.println(" XXX Clique! Sem munição na " + this.nome + ". XXX");
            alvo.receberDano(0); 
            return 0;
        }
    }
    
    @Override
    public String statusMunição() {
        return String.valueOf(municao);
    }
}