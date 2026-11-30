package modifie;

public class Pizza {
    private String taille = "";
    private String pate = "";
    private String sauce = "";
    private String fromage = "";
    private String garniture = "";

    public void setTaille(String taille) { this.taille = taille; }
    public void setPate(String pate) { this.pate = pate; }
    public void setSauce(String sauce) { this.sauce = sauce; }
    public void setFromage(String fromage) { this.fromage = fromage; }
    public void setGarniture(String garniture) { this.garniture = garniture; }

    public void print() {
        System.out.println("Pizza " + taille + " [Pate = " + pate + ", Sauce = " + sauce
                + ", Fromage = " + fromage + ", Garniture = " + garniture + "]");
    }
}
