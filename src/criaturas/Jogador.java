package criaturas;

import java.util.List;

import armas.Arma; 
public class Jogador extends Criatura {
    private List<Arma> armas;

    public Jogador(String nome, List<Arma> armasIniciais) {
        super(nome, 120, 0); 
        this.armas = armasIniciais;
    }

    public void atacar(Criatura alvo, int indiceArma) {
        if (!estaViva()) {
            System.out.println("!!! Você está derrotado e não pode atacar. !!!");
            return;
        }

        int index = indiceArma - 1;

        if (index >= 0 && index < armas.size()) {
            Arma arma = armas.get(index);
            arma.atacar(alvo);
        } else {
            System.out.println("Arma inválida. Você perdeu sua chance de atacar!");
        }
    }

    public List<Arma> getArmas() { return armas; }
}