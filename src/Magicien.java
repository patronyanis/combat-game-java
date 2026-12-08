
public class Magicien extends Personnage {

	private boolean bouclierActif = false;

    public Magicien() {
        super("Magicien", 100, 20);
    }

    @Override
    public void pouvoirSpecial(Personnage cible) {
        bouclierActif = true;
        System.out.println("✨ Le Magicien crée un Bouclier Magique ! Aucun dégât au prochain tour !");
    }

    @Override
    public void subirDegats(int dmg) {
        if (bouclierActif) {
            System.out.println("🛡️ Le bouclier du Magicien bloque l'attaque !");
            bouclierActif = false;
        } else {
            super.subirDegats(dmg);
        }
    }

}
