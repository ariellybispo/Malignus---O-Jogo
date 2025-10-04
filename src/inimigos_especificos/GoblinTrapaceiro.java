package inimigos_especificos;

import defesas.DefesaBloqueio;
import java.util.Random;

import criaturas.Criatura;
import criaturas.Inimigo;
public class GoblinTrapaceiro extends Inimigo {
    private static final Random random = new Random();

    public GoblinTrapaceiro() {
        super(
            "Goblin Trapaceiro", 60, 25, 
            new DefesaBloqueio(0), 
            "O Goblin aparece rindo, um brilho malicioso em seus olhos!",
            "O Goblin grita e cai em sua própria armadilha."
        );
    }

    @Override
    public void atacar(Criatura alvo) {
        if (!estaViva()) return;
        
        if (random.nextDouble() < 0.5) {
            System.out.println(this.nome + " tenta um ataque sorrateiro, mas escorrega e ERRA!");
        } else {
            System.out.println(this.nome + " lança um golpe sujo e rápido!");
            super.atacar(alvo);
        }
    }
}