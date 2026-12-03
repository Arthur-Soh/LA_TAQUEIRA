import java.time.LocalDateTime;
import java.util.*;
public class Commande {
    private int numero;                    // 0 tant que la commande n'est pas validée
    private final String nomClient;
    private LocalDateTime dateHeure;       // null tant que la commande n'est pas validée
    private final ModeConsommation mode;
    private StatutConsommation statut;
    private final List<LigneCommande> lignes = new ArrayList<>();

    public Commande(String nomClient, ModeConsommation mode) {
        this.nomClient = nomClient;
        this.mode = mode;
        this.statut = StatutConsommation.EN_COURS;
    }
    // Vérifie que la commande est encore en cours, puis ajoute un article avec sa quantité à la commande.
    public void ajouter(Article article, int qte) {
        verifierEnCours();
        if (article == null) {
            throw new IllegalArgumentException("Article invalide.");
        }
        if (article instanceof Menu) {
            Menu menu = (Menu) article;
            if (!menu.estComplet()) {
                throw new IllegalStateException("Impossible d'ajouter un menu incomplet."
                );
            }
        }
        lignes.add(new LigneCommande(article, qte));
    }

    // Vérifie que la commande est modifiable et que l'index existe, puis supprime la ligne correspondante
    // index commence à 0 (première ligne = 0). 
    public void supprimer(int index) {
        verifierEnCours();
        verifierIndex(index);
        lignes.remove(index);
    }
    // Vérifie que la commande est modifiable et que l'index existe, puis met à jour la quantité de l'article concerné
    public void modifierQuantite(int index, int qte) {
        verifierEnCours();
        verifierIndex(index);
        lignes.get(index).setQuantite(qte);
    }
    // Parcourt toutes les lignes de la commande et additionne leurs sous-totaux pour calculer le montant total
    public double calculerTotal() {
        double total = 0;
        for (LigneCommande l : lignes) {
            total += l.getSousTotal();
        }
        return total;
    }
    
    // Vérifie si la commande ne contient aucune ligne et retourne true si elle est vide
    public boolean estVide() {
        return lignes.isEmpty();
    }
    
    //Vérifie que la commande est en cours, lui attribue un numéro et une date, puis change son statut en VALIDE
    public void valider(int numero, LocalDateTime dateHeure) {
        verifierEnCours();
        if (lignes.isEmpty()) {
            throw new IllegalStateException(
                    "Impossible de valider une commande vide."
            );
        }
        for (LigneCommande ligne : lignes) {
            Article article = ligne.getArticle();
            if (article instanceof Menu) {
                Menu menu = (Menu) article;
                if (!menu.estComplet()) {
                    throw new IllegalStateException(
                            "Le menu " + menu.getNom()
                                    + " est incomplet."
                    );
                }
            }
        }

        this.numero = numero;
        this.dateHeure = dateHeure;
        this.statut = StatutConsommation.VALIDE;
    }
    //Vérifie que la commande est en cours, puis change son statut en ABANDONNEE
    public void abandonner() {
        if (statut != StatutConsommation.EN_COURS
                && statut != StatutConsommation.VALIDE) {

            throw new IllegalStateException(
                    "Cette commande ne peut plus être abandonnée."
            );
        }
        this.statut = StatutConsommation.ABANDONNEE;
    }
    //Commande servie
    public void marquerServie() {

        if (statut != StatutConsommation.VALIDE) {
            throw new IllegalStateException(
                    "Seule une commande validée peut être servie."
            );
        }

        statut = StatutConsommation.SERVIE;
    }
    
    // ----------Getters--------------
    public int getNumero() {
        return numero;
    }

    public String getNomClient() {
        return nomClient;
    }

    public LocalDateTime getDateHeure() {
        return dateHeure;
    }

    public ModeConsommation getMode() {
        return mode;
    }

    public StatutConsommation getStatut() {
        return statut;
    }



    //Vérifie que la commande possède le statut EN_COURS et déclenche une exception si elle n'est plus modifiable
    private void verifierEnCours() {
        if (statut != StatutConsommation.EN_COURS) {
            throw new IllegalStateException("La commande n'est plus modifiable (statut : " + statut + ").");
        }
    }
    // Vérifie que l'index fourni correspond à une ligne existante et déclenche une exception dans le cas contraire
    private void verifierIndex(int index) {
        if (index < 0 || index >= lignes.size()) {
            throw new IndexOutOfBoundsException("Ligne inexistante : " + index);
        }
    }
    public List<LigneCommande> getLignes() {
        return Collections.unmodifiableList(lignes);
    }
}
