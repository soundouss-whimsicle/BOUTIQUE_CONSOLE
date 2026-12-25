import java.util.Objects;
    //1) on passe produit en abstract (tout les tests avec produits seront des erreur, car maitenant on ne peut pas instancier produit)
    public abstract class  Produit implements Taxable, Comparable<Produit> {
        // Constante : seuil sous lequel le stock est considéré comme bas
        public static final int STOCK_MINIMAL = 5;

        private final String reference;
        private final int id; // identifiant unique, attribué automatiquement et jamais modifié
        private static int nbProduit = 0;
        private String nom;
        private String categorie;
        private int stock;//c'est la qtte en stock
        private double prix;

        //2) on ajoute classe abstraite
        public abstract double calculerPrixFinal();

        //=====================================================================
        // Le prix hors taxe d'un produit est son prix final (remise ou majoration comprises)
        @Override
        public double getPrixHT() {
            return calculerPrixFinal();
        }
        //=====================================================================
        //LES GETTERS ET LES SETTERS
        public String getReference(){
            return reference;
        }

        public int getId(){
            return id;
        }

        public String getNom(){
            return nom;
        }

        public String getCategorie() {
            return categorie;
        }

        public int getStock() {
            return stock;
        }

        public double getPrix(){
            return prix;
        }

        //id n'a pas besoin d'un setter car elle ne pourra pas etre modifié par contre les autres le peuvent
        //Les setter on les a ajouté final afin que la validation ne puisse être contournée par une classe fille et que son appel depuis le constructeur soit sûr, aka pour que les filles ne puisse pas les redefinir
        //plus un constructeur ne doit appeler que des méthodes private ou final, jamais une méthode qu’une classe fille pourrait redéfinir.
        public final void setNom(String nom){
            if(nom != null &&  !nom.isBlank()){
                this.nom = nom;
            }else {
                //System.out.println("Entrez un nom valide!");
                throw new IllegalArgumentException("Le nom ne peut pas etre nulle ou vide: " + nom);
            }
        }

        public final void setCategorie(String categorie){
            if(categorie != null &&  !categorie.isBlank()){
                this.categorie = categorie;
            }else {
                //System.out.println("Entrez une catégorie valide!"); Le println n'est pas une vraie réaction, car le programme continue
                throw new IllegalArgumentException("La catégorie ne peut pas etre nulle ou vide: " + categorie);
            }
        }

        public final void setStock(int stock){
            if(stock >= 0){
                this.stock = stock;
            }else {
                //System.out.println("Quantité en stock non valide!");
                throw new IllegalArgumentException("La quantité en stock ne peut pas être négatif : " + stock);
            }
        }

        public final void setPrix(double prix){
            if(estPrixValide(prix)) { // au lieu de : if (prix > 0)
                this.prix = prix;
            }else {
                //System.out.println("Prix non valide");
                throw new IllegalArgumentException("Le prix ne peut pas être négatif ou nul : " + prix);
            }
        }

        //LES CONSTRUCTEURS
        //on rend les constructeurs protected
        //public
        protected Produit(String reference, String nom, String categorie, int stock, double prix) {
            if(reference == null || reference.isEmpty()){
                throw new IllegalArgumentException("Reference invalide");
            }
            this.reference = reference;
            setNom(nom);
            setCategorie(categorie);
            setStock(stock);
            setPrix(prix);
            nbProduit++; // incrémenté après la validation, pour qu'un produit invalide ne consomme pas d'id
            this.id = nbProduit; // this.id désigne l'attribut de l'objet
        }
        //public
        protected Produit(String reference, String nom, String categorie, double prix){
            this(reference, nom, categorie,0 , prix);
        }

        // Constructeur de copie : crée un nouveau produit avec les mêmes valeurs
        // que l'original, mais avec un NOUVEL id (le compteur avance)
        //public
        protected Produit(Produit autre) {
            this(autre.getReference(), autre.getNom(), autre.getCategorie(), autre.getStock(), autre.getPrix());
        }

        @Override
        public String toString(){
            return "#" + id + " nom:" + nom + "| categorie:" + categorie+ "| prix:" + prix + " MAD" + "| stock:" + stock;

        }


        // Méthode d'instance qui utilise la constante
        public boolean estStockBas() {
            return stock < STOCK_MINIMAL;
        }

        // Méthodes static utilitaires : s'appellent avec Produit.nomMethode(...), sans créer d'objet
        public static int getNbProduit() {
            return nbProduit;
        }

        public static boolean estPrixValide(double prix) {
            return prix > 0;
        }

        // Deux produits sont égaux s'ils ont le même reference
        @Override
        public boolean equals(Object obj) {
            if (this == obj) return true;
            if (obj == null || getClass() != obj.getClass()) return false;
            Produit autre = (Produit) obj;
            return reference.equals(autre.reference);//pour string equals compare les vals, == compare les refs
        }

        // Obligatoire quand on redéfinit equals : même critère que equals
        @Override
        public int hashCode() {
            return Objects.hash(reference);
        }

        // Retire une quantite du stock. L'etat n'est modifie qu'apres les verifications.
        public void retirerStock(int quantite) throws StockInsuffisantException {
            if (quantite <= 0) {
                throw new IllegalArgumentException(
                        "Quantite invalide : " + quantite + " (doit etre > 0)");
            }
            if (quantite > stock) {
                throw new StockInsuffisantException(nom, quantite, stock);
            }
            stock -= quantite;
        }

        // Ordre naturel : par prix croissant
        @Override
        public int compareTo(Produit autre) {
            return Double.compare(getPrix(), autre.getPrix());
        }

    }

