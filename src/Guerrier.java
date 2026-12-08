
public class Guerrier extends Personnage {

	public Guerrier() {
        super("Guerrier", 120, 20);
    }

    @Override
    public void pouvoirSpecial(Personnage cible) {
        int dmg = damage * 2;
        cible.subirDegats(dmg);
        System.out.println("⚔️ Le Guerrier entre en Rage et inflige " + dmg + " dégâts !");
    }

}
