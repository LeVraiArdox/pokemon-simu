public class PokemonFeu extends Pokemon {
    public PokemonFeu(String nom, int hp, int atk) {
        super(nom, hp, atk);
    }

    @Override
    public void attack(Pokemon cible) {
        if (!this.isDead()) {
            int damage = this.getAtk();
            // Si la cible n'est pas de type Plante, infliger le double de dégâts, et si c'est de type Eau ou Feu, infliger la moitié des dégâts
            if (!(cible instanceof PokemonPlante)) {
                damage = (int) (damage * 2.0);
            } else if (cible instanceof PokemonEau || cible instanceof PokemonFeu) {
                damage = (int) (damage * 0.5);
            }
            cible.reduceHp(damage);
        }
    }
}
