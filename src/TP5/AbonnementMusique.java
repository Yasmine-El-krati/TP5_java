package TP5;

public class AbonnementMusique extends Abonnement implements Reducible{
	 	private int nbPlaylists;
	    private boolean optionOffline;

	    public AbonnementMusique(String nom, double prixBase, int nbProfils,
	                             int nbPlaylists, boolean optionOffline) {
	        super(nom, prixBase, nbProfils);
	        this.nbPlaylists = nbPlaylists;
	        this.optionOffline = optionOffline;
	    }

	    

	    @Override
	    public double calculerCoutMensuel() {
	        double cout = getPrixBase();
	        if (optionOffline) cout += 15;
	        return cout;
	    }

	    @Override
	    public int calculerScoreSatisfaction() {
	        int score = 50;
	        if (nbPlaylists > 20) score += 20;
	        if (optionOffline) score += 20;
	        if (getNbProfils() > 1) score += 10;
	        return Math.min(score, 100);
	    }

	    @Override
	    public boolean estEligibleReduction(double pourcentage) {
	        return pourcentage > 0 && pourcentage <= 30;
	    }

	    @Override
	    public double appliquerReduction(double pourcentage) {
	        if (!estEligibleReduction(pourcentage)) {
	            System.out.println("Réduction de " + pourcentage + "% refusée (max 30%).");
	            return calculerCoutMensuel();
	        }
	        return calculerCoutMensuel() * (1 - pourcentage / 100.0);
	    }

	 
}
