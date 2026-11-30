
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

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

    public void ajouter(Article article, int qte) {
        verifierEnCours();
        lignes.add(new LigneCommande(article, qte));
    }

    /** index commence à 0 (première ligne = 0). */
    public void supprimer(int index) {
        verifierEnCours();
        verifierIndex(index);
        lignes.remove(index);
    }

    public void modifierQuantite(int index, int qte) {
        verifierEnCours();
        verifierIndex(index);
        lignes.get(index).setQuantite(qte);
    }

    public double calculerTotal() {
        double total = 0;
        for (LigneCommande l : lignes) {
            total += l.getSousTotal();
        }
        return total;
    }

    public boolean estVide() {
        return lignes.isEmpty();
    }

    public void valider(int numero, LocalDateTime dateHeure) {
        verifierEnCours();
        this.numero = numero;
        this.dateHeure = dateHeure;
        this.statut = StatutConsommation.VALIDE;
    }

    public void abandonner() {
        verifierEnCours();
        this.statut = StatutConsommation.ABANDONNEE;
    }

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

    public List<LigneCommande> getLignes() {
        return Collections.unmodifiableList(lignes);
    }

    private void verifierEnCours() {
        if (statut != StatutConsommation.EN_COURS) {
            throw new IllegalStateException("La commande n'est plus modifiable (statut : " + statut + ").");
        }
    }

    private void verifierIndex(int index) {
        if (index < 0 || index >= lignes.size()) {
            throw new IndexOutOfBoundsException("Ligne inexistante : " + index);
        }
    }
}