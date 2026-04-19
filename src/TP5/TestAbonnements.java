package TP5;

public class TestAbonnements {

	public static void main(String[] args) {
		
        Abonnement[] abonnements = {
            new AbonnementVideo("Netflix Premium", 79.0, 4, true, true),
            new AbonnementMusique("Spotify Family", 49.0, 3, 25, true),
            new AbonnementJeux("Xbox Game Pass", 89.0, 2, 60, 45)
        };

        
        System.out.println("LISTE DES ABONNEMENTS : ");
       
        for (Abonnement a : abonnements) {
            a.afficherInfos();
            System.out.println();
        }

       
        Reducible[] reducibles = {
            new AbonnementVideo("Netflix Basic", 59.0, 1, true, false),
            new AbonnementMusique("Spotify Solo", 39.0, 1, 15, false)
        };

       
        System.out.println("TEST DES RÉDUCTIONS : ");
       

        double[] pourcentages = {20.0, 50.0};

        for (Reducible r : reducibles) {
            String nom = ((Abonnement) r).getNom();
            System.out.println("nom :  " + nom );
            double coutBase = ((Abonnement) r).calculerCoutMensuel();
            System.out.println("Coût de base : "+ coutBase);

            for (double p : pourcentages) {
                if (r.estEligibleReduction(p)) {
                    double coutReduit = r.appliquerReduction(p);
                    System.out.println("Réduction "+ p +"%% => "+coutReduit +"  DH  [ACCEPTÉE]");
                } else {
                    System.out.printf("Réduction "+ p +"%% [REFUSÉE - max 30%%]%n");
                }
            }
            System.out.println();
        }


	}

}
