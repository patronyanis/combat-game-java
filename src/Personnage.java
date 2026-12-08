
public abstract class Personnage {

	
	 protected String nom;
	    protected int health;
	    protected int damage;

	    public Personnage(String nom, int health, int damage) {
	        this.nom = nom;
	        this.health = health;
	        this.damage = damage;
	    }

	    public boolean estMort() {
	        return health <= 0;
	    }

	    public void attaqueSimple(Personnage cible) {
	        cible.subirDegats(damage);
	        System.out.println(nom + " attaque " + cible.nom + " et inflige " + damage + " dégâts !");
	    }

	    public void subirDegats(int dmg) {
	        health -= dmg;
	        if (health < 0) health = 0;
	    }

	    public String getStatus() {
	        return nom + " | HP: " + health;
	    }

	    public abstract void pouvoirSpecial(Personnage cible);
	    
}
