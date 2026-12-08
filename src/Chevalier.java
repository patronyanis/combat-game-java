
public class Chevalier extends Personnage {

	 public Chevalier() {
	        super("Chevalier", 150, 18);
	    }

	    @Override
	    public void pouvoirSpecial(Personnage cible) {
	        int dmg = 25;
	        cible.subirDegats(dmg);
	        System.out.println("🛡️ Le Chevalier utilise un Coup Sacré et inflige " + dmg + " dégâts !");
	    }

}
