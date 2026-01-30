public class Main {
    public static void main(String[] args) {

        // Création de quelques Pokémon pour tester
        Pokemon pikachu = new Pokemon("Pikachu", 100, 20);
        PokemonFeu charmander = new PokemonFeu("Salameche", 80, 25);
        PokemonEau squirtle = new PokemonEau("Carapuce", 90, 15);
        PokemonPlante bulbasaur = new PokemonPlante("Bulbizarre", 85, 18);

        System.out.println("Avant l'attaque:");
        System.out.println(pikachu);
        System.out.println(charmander);
        System.out.println(squirtle);
        System.out.println(bulbasaur);

        // Simuler quelques attaques
        System.err.println("Pikachu attaque Salameche");
        pikachu.attaquer(charmander);
        System.err.println("Salameche attaque Carapuce");
        charmander.attaquer(squirtle);
        System.err.println("Carapuce attaque Bulbizarre");
        squirtle.attaquer(bulbasaur);
        System.err.println("Bulbizarre attaque Pikachu");
        bulbasaur.attaquer(pikachu);

        System.out.println("\nAprès l'attaque:");
        System.out.println(pikachu);
        System.out.println(charmander);
        System.out.println(squirtle);
        System.out.println(bulbasaur);
    }
}
