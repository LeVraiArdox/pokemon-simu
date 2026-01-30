public class Pokemon {
    private String nom;
    private int hp;
    private int atk;

    public Pokemon(String nom, int hp, int atk) {
        this.nom = nom;
        this.hp = hp;
        this.atk = atk;
    }

    public boolean isDead() {
        // Vérifier si le Pokémon est mort (HP <= 0)
        return this.hp <= 0;
    }

    public void attack(Pokemon cible) {
        // Verifier si le Pokémon attaquant est vivant, puis infliger des dégâts égaux à son attaque au Pokémon cible
        if (!this.isDead()) {
            cible.hp -= this.atk;
            if (cible.hp < 0) {
                cible.hp = 0;
            }
        }
    }

    public void reduceHp(int damage) {
        this.hp -= damage;
        if (this.hp < 0) {
            this.hp = 0;
        }
    }

    @Override
    public String toString() {
        return this.nom + " (HP: " + this.hp + ", ATK: " + this.atk + ")";
    }
    
    public int getAtk() {
        return atk;
    }


}
