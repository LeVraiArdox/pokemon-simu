public class PokemonPlante extends Pokemon {
    public PokemonPlante(String nom, int hp, int atk) {
        super(nom, hp, atk);
    }

    @Override
    public void attaquer(Pokemon cible) {
        if (!this.isDead()) {
            int damage = this.getAtk();
            // Si la cible est de type Eau, infliger le double de dégâts, et si c'est de type Feu ou Plante, infliger la moitié des dégâts
            if (cible instanceof PokemonEau) {
                damage = (int) (damage * 2.0);
            } else if (cible instanceof PokemonFeu || cible instanceof PokemonPlante) {
                damage = (int) (damage * 0.5);
            }
            cible.reduceHp(damage);
        }
    }
}