
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Restaurant {

    private String nom;
    private Carte carte;
    private int prochainNumero;
    private final ArrayList<Commande> fileAttente = new ArrayList<>();
    private ArrayList<Commande> commandes;

    public Restaurant(String nom, Carte carte) {
        this.nom = nom;
        this.carte = carte;
        this.prochainNumero = 1;
        this.commandes = new ArrayList<>();
    }

    public String getNom() {
        return nom;
    }

    public Carte getCarte() {
        return carte;
    }

    public List<Commande> getFileAttente() {
        return Collections.unmodifiableList(fileAttente);
    }

    public Commande demarrerCommande(String nomClient, ModeConsommation mode) {
        return new Commande(nomClient, mode);
    }

    public void valider(Commande commande) {

        if (commande == null) {
            throw new IllegalArgumentException("Commande invalide.");
        }

        if (commande.estVide()) {
            throw new IllegalStateException(
                    "Impossible de valider une commande vide."
            );
        }

        commande.valider(prochainNumero, LocalDateTime.now());

        fileAttente.add(commande);
        commandes.add(commande);

        prochainNumero++;
    }

    public void abandonner(Commande commande) {

        if (commande == null) {
            throw new IllegalArgumentException("Commande invalide.");
        }

        if (commande.getStatut() == StatutConsommation.VALIDE) {
            fileAttente.remove(commande);
        }

        commande.abandonner();
    }

    public Commande servirProchaine() {

        if (fileAttente.isEmpty()) {
            throw new IllegalStateException(
                    "Aucune commande en attente."
            );
        }

        Commande commande = fileAttente.remove(0);
        commande.marquerServie();

        return commande;
    }

    public Commande servir(int numero) {
        java.util.Iterator<Commande> iterator = fileAttente.iterator();
        while (iterator.hasNext()) {
            Commande commande = iterator.next();
            if (commande.getNumero() == numero) {
                iterator.remove();
                commande.marquerServie();
                return commande;
            }
        }
        throw new IllegalArgumentException(
                "La commande n°" + numero + " n'est pas présente dans la file d'attente.");
    }

    public Commande retrouver(int numero) {

        for (Commande commande : commandes) {

            if (commande.getNumero() == numero) {
                return commande;
            }
        }

        throw new IllegalArgumentException(
                "Commande n°" + numero + " introuvable."
        );
    }
}
