public class StockInsuffisantException extends Exception {
    private final int demandee;
    private final int disponible;

    public StockInsuffisantException(String produit, int demandee, int disponible) {
        super("Stock insuffisant pour '" + produit + "' : demande "
                + demandee + ", disponible " + disponible);
        this.demandee = demandee;
        this.disponible = disponible;
    }

    public int getDemandee() {
        return demandee;
    }

    public int getDisponible() {
        return disponible;
    }
}