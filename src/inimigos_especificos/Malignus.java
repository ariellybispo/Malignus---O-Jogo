package inimigos_especificos;

import criaturas.Criatura;
import criaturas.Inimigo;
import defesas.DefesaBloqueio;
public class Malignus extends Inimigo {
    public Malignus() {
        super(
            "Malignus, o Abismo", 120, 18, 
            new DefesaBloqueio(5),
            "Malignus solta um rugido que faz as paredes tremerem!",
            "O abismo se fecha... por enquanto."
        );
    }

    @Override
    public void atacar(Criatura alvo) {
        if (!estaViva()) return;
        System.out.println(this.getNome() + " solta um rugido que faz as paredes tremerem!");
        System.out.println(" <-------------< ROAR!");
        super.atacar(alvo);
    }
}