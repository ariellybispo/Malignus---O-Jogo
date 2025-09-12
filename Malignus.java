public class Malignus extends Inimigo {

    public Malignus() {
        super("Malignus", 1000, 50);
    }

    @Override
    public void fraseDeApresentacao() {  
       System.err.println("Eu vou te mataaaaaarrrr mua mua mua");
    }

    @Override
    public void fraseDeMorte() {
       System.err.println("Nãoooooooooooooo");
    }
    
}
