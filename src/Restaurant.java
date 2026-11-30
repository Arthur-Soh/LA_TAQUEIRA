public class Restaurant {

    private String nom;
    private Carte carte;
    private int prochainNumero;
    private ArrayList<Commande> fileAttente;
    private ArrayList<Commande> commandes;

    public Restaurant(String nom, Carte carte) {
        this.nom = nom;
        this.carte = carte;
        this.prochainNumero = 1;
        this.fileAttente = new ArrayList<>();
        this.commandes = new ArrayList<>();
    }

     public String getNom() {
        return nom;
    }

    public Carte getCarte() {
        return carte;
    }

