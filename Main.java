public class Main {
    public static void main(String[] args) {

        PokemonFeu salameche = new PokemonFeu("Salameche", 100, 20);
        PokemonEau carapuce = new PokemonEau("Carapuce", 100, 15);
        PokemonPlante bulbizarre = new PokemonPlante("Bulbizarre", 100, 18);

        // Salameche vs Carapuce
        System.out.println("SALAMECHE VS CARAPUCE");

        // Salameche puis Carapuce attaquent alternativement jusqu'à ce que l'un des deux soit mort
        while (!salameche.isDead() && !carapuce.isDead()) {
            
            System.out.println("\n-> " + salameche.getClass().getSimpleName() + " attaque !");
            salameche.attaquer(carapuce); 
            System.out.println("Résultat : " + carapuce);

            if (carapuce.isDead()) {
                break; 
            }

            System.out.println("\n-> " + carapuce.getClass().getSimpleName() + " attaque !");
            carapuce.attaquer(salameche);
            System.out.println("Résultat : " + salameche);
        }

        System.out.println("\nFIN DU COMBAT");
        if (salameche.isDead() && carapuce.isDead()) {
            System.out.println("Double KO !");
        } else if (salameche.isDead()) {
            System.out.println("Le vainqueur est " + carapuce.toString());
        } else {
            System.out.println("Le vainqueur est " + salameche.toString());
        }
        
        // test rapide sur le type plante
        System.out.println("\nTest rapide Plante vs Eau");
        System.out.println("Avant : " + carapuce);
        bulbizarre.attaquer(carapuce); // Car x2
        System.out.println("Après : " + carapuce);
    }
}