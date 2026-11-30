package modifie;

public class MonteurPizzaReine extends MonteurPizza {
    public MonteurPizzaReine(String taille) {
        super(taille);
    }

    @Override
    public void monterPate() {
        pizza.setPate("croisée");
    }

    @Override
    public void monterSauce() {
        pizza.setSauce("douce");
    }

    @Override
    public void monterFromage() {
        pizza.setFromage("emmental");
    }

    @Override
    public void monterGarniture() {
        pizza.setGarniture("jambon+champignon");
    }
}
