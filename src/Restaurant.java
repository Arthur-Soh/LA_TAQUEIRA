import java.time.LocalDateTime;
import java.util.ArrayList;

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

    public ArrayList<Commande> getFileAttente() {
        return fileAttente;
    }

    public Commande demarrerCommande(String nomClient, ModeConsommation mode) {
        return new Commande(nomClient, mode);
    }

    public void valider(Commande commande) {
        if (commande.estVide()) {
            throw new IllegalStateException("Impossible de valider une commande vide.");
        }
        commande.valider(prochainNumero, LocalDateTime.now());
        fileAttente.add(commande);
        commandes.add(commande);
        prochainNumero = prochainNumero + 1;
    }

    public void abandonner(Commande commande) {
        commande.abandonner();
    }

    public Commande servirProchaine() {
        if (fileAttente.size() == 0) {
            throw new IllegalStateException("Aucune commande en attente.");
        }
        return fileAttente.remove(0);
    }

    public Commande retrouver(int numero) {
        for (Commande commande : commandes) {
            if (commande.getNumero() == numero) {
                return commande;
            }
        }
        throw new IllegalArgumentException("Commande n°" + numero + " introuvable.");
    }
}