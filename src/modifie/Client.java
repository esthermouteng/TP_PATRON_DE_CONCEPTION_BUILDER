package modifie;

public class Client {
    public static void main(String[] args) {
        Directeur directeur = new Directeur();

        System.out.println("... Pizza Reine Fabriquée ...");
        directeur.construirePizzaReine("moyenne").print();

        System.out.println("... Pizza Piquante Fabriquée ...");
        directeur.construirePizzaPiquante("grande").print();

        System.out.println("... Pizza Patate Fabriquée ...");
        directeur.construirePizzaPatate("petite").print();
    }
}
