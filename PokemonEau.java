public class PokemonEau extends Pokemon {
    public PokemonEau(String nom, int hp, int atk) {
        super(nom, hp, atk);
    }

    @Override
    public void attaquer(Pokemon cible) {
        if (!this.isDead()) {
            int damage = this.getAtk();
            if (cible instanceof PokemonFeu) {
                damage = (int) (damage * 2.0);
            } else if (cible instanceof PokemonPlante || cible instanceof PokemonEau) {
                damage = (int) (damage * 0.5);
            }
            cible.reduceHp(damage);
        }
    }
    
}
