import java.util.Random;
import java.util.Scanner;

public class Jogador extends Criatura {

    int ataqueFraco = 40;
    int ataqueForte = 200;
    int chance = 50;

    public Jogador(String nome) {
        super(nome, 1000);
    }

    @Override
    public void fazAtaque(Criatura criaturaAtacada) {
    
        Scanner sc = new Scanner(System.in);

        System.out.println("Escolha sua arma:");
        System.out.println("1) Faca - dano:" + this.ataqueFraco + " - chance: 100%");
        System.out.println("2) Arco e Flecha - dano:"  + this.ataqueForte + "- chance: 50%");
        int escolha = sc.nextInt();
        while ( escolha < 1 || escolha > 2) { 
            System.out.println("Número Invalido, digite Novamente!");
            escolha = sc.nextInt();
        }

        if( escolha == 1 ){
            System.out.println("Ataque atingiu o inimigo");
            criaturaAtacada.tomaDano(ataqueFraco);
        } else {
            Random rd = new Random();
            int sorteio = rd.nextInt(0,100);
            if(sorteio < this.chance){
                //caso positivo
                System.out.println("Ataque atingiu o Malignus");
                criaturaAtacada.tomaDano(this.ataqueForte);
            } else {
                //caso negativo
                System.out.println("Ataque não atingiu o inimigo.");
            }

        }

    }

    @Override
    public void fraseDeApresentacao() {
          System.out.println("Não contava com minha astucia!!!!!");    }

    @Override
    public void fraseDeMorte() {
System.out.println("pipippipipipippi");    }
    
}
