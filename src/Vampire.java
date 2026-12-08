
public class Vampire extends Personnage {

	public Vampire() {
        super("Vampire", 100, 20);
    }

    @Override
    public void pouvoirSpecial(Personnage cible) {
        int dmg = 27;
        cible.subirDegats(dmg);
        this.health += 10;
        System.out.println("🩸 Le Vampire draine la vie : " + dmg + " dégâts et +10 HP !");
    }
}
