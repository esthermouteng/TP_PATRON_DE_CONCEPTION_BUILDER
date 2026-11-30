 package modifie;

public abstract class MonteurPizza {
    protected Pizza pizza = new Pizza();

    protected MonteurPizza(String taille) {
        pizza.setTaille(taille);
    }

    public Pizza getPizza() {
        monterPate();
        monterSauce();
        monterFromage();
        monterGarniture();
        return pizza;
    }

    public abstract void monterPate();
    public abstract void monterSauce();
    public abstract void monterFromage();
    public abstract void monterGarniture();
}
