public class ProduitAlimentaire extends Produit implements Imprimable {
    private int  joursRestant;//les jours restant avant la peremption du produit
    private static final int SEUIL = 3;
    private static final double REMISE = 0.30;//30%

    //constructeur
    public ProduitAlimentaire(String reference, String nom, String categorie, int stock, double prix, int joursRestant){
        super(reference, nom, categorie, stock, prix);
        setJoursRestant(joursRestant);
    }
    //getter et setter
    public int getJoursRestant() {
        return joursRestant;
    }
    public final void setJoursRestant(int joursRestant){
        if(joursRestant >=0){
            this.joursRestant = joursRestant;
        }else{
            System.out.println("Jours restants invalides: " + joursRestant + "(valeur refusee)");
        }
    }

//l'idee c est que la remise est faite seulement si les jours avant peremption du produit sont inferieur ou egal au seuil de 3 jours
    @Override
    public double calculerPrixFinal(){
        if (joursRestant <= SEUIL){
            return getPrix() * (1 - REMISE);
        }
        return getPrix();
    }

    @Override
    public String toString(){
        return super.toString()+ "|" + joursRestant + " jour(s) restant(s) |" + "Nouveau prix: " + calculerPrixFinal();
    }
    @Override
    public String versTexte() {
        return "Produit alimentaire : " + toString();
    }

    /*public boolean estPerime(){
        if (joursRestant == 0){
            return true;// cad il est perime
        }
        return false;
    }*/
    //c est mieux de faire:
    public boolean estPerime() {
        return joursRestant == 0;
    }//plus concise
}
