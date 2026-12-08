

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Combat {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== Choisissez 3 joueurs parmi les 4 ===");

        List<Personnage> tous = List.of(
                new Magicien(),
                new Guerrier(),
                new Chevalier(),
                new Vampire()
        );

        List<Personnage> joueurs = new ArrayList<>();

        for (int i = 0; i < 3; i++) {
            joueurs.add( choisirPersonnage(sc, tous, i+1) );
        }

        System.out.println("\n=== Début du combat entre 3 joueurs ! ===");

        // ----------- BOUCLE DE COMBAT -------------
        while (joueurs.stream().filter(j -> !j.estMort()).count() > 1) {

            for (Personnage attaquant : joueurs) {

                if (attaquant.estMort()) continue;

                System.out.println("\nTour de " + attaquant.getStatus());

                Personnage cible = choisirCible(sc, joueurs, attaquant);

                System.out.println("1- Attaque simple");
                System.out.println("2- Pouvoir spécial");
                int c = sc.nextInt();

                if (c == 1) attaquant.attaqueSimple(cible);
                else attaquant.pouvoirSpecial(cible);

                if (joueurs.stream().filter(j -> !j.estMort()).count() == 1)
                    break;
            }
        }

        // ----------- GAGNANT -------------
        Personnage gagnant = joueurs.stream().filter(j -> !j.estMort()).findFirst().get();
        System.out.println("\n🏆 Le gagnant est : " + gagnant.nom);

        sc.close();
    }


    public static Personnage choisirPersonnage(Scanner sc, List<Personnage> liste, int num) {
        System.out.println("Choisissez le joueur " + num + ": ");
        for (int i = 0; i < liste.size(); i++) {
            System.out.println((i+1) + "- " + liste.get(i).nom);
        }

        int choix;
        do {
            choix = sc.nextInt();
        } while (choix < 1 || choix > liste.size());

        return liste.get(choix - 1);
    }


    public static Personnage choisirCible(Scanner sc, List<Personnage> joueurs, Personnage attaquant) {
        System.out.println("Choisissez une cible :");

        int index = 1;
        for (Personnage p : joueurs) {
            if (p != attaquant && !p.estMort()) {
                System.out.println(index + "- " + p.getStatus());
            }
            index++;
        }

        int choix;
        do { choix = sc.nextInt(); } while (choix < 1 || choix > joueurs.size()
                || joueurs.get(choix-1) == attaquant
                || joueurs.get(choix-1).estMort());

        return joueurs.get(choix - 1);
    }
}
