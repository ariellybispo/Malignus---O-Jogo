package inimigos_especificos;

import criaturas.Criatura;
import criaturas.Inimigo;
import defesas.DefesaEsquivaBloqueio;
public class EspectroDaSombra extends Inimigo {
    public EspectroDaSombra() {
        super(
            "Espectro da Sombra", 80, 12, 
            new DefesaEsquivaBloqueio(8), 
            "Uma névoa fria anuncia a chegada do Espectro...",
            "A Sombra se dissipa lentamente na escuridão."
        );
    }
}