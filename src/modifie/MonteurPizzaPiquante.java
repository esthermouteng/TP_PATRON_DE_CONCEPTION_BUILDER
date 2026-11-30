package modifie;

public class MonteurPizzaPiquante extends MonteurPizza {
    public MonteurPizzaPiquante(String taille) {
        super(taille);
    }

    @Override
    public void monterPate() {
        pizza.setPate("feuilletée");
    }

    @Override
    public void monterSauce() {
        pizza.setSauce("piquante");
    }

    @Override
    public void monterFromage() {
        pizza.setFromage("mozzarella");
    }

    @Override
    public void monterGarniture() {
        pizza.setGarniture("pepperoni+salami");
    }
}
