package modifie;

public class Directeur {
    
    public Pizza construire(MonteurPizza monteur) {
        return monteur.getPizza();
    }

    public Pizza construirePizzaPatate(String taille) {
        return construire(new MonteurPizzaPatate(taille));
    }

    public Pizza construirePizzaReine(String taille) {
        return construire(new MonteurPizzaReine(taille));
    }

    public Pizza construirePizzaPiquante(String string) {
        return construire(new MonteurPizzaPiquante(string));
    }
}
