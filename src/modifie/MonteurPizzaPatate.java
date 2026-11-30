package modifie;

public class MonteurPizzaPatate extends MonteurPizza {
    public MonteurPizzaPatate(String taille) {
        super(taille);
    }

    @Override
    public void monterPate() {
        pizza.setPate("fine");
    }

    @Override
    public void monterSauce() {
        pizza.setSauce("tomate");
    }

    @Override
    public void monterFromage() {
        pizza.setFromage("chèvre");
    }

    @Override
    public void monterGarniture() {
        pizza.setGarniture("poivron++patate");
    }
}
