package fr.cours.info.tp.ferroviaire.cartographie;

import fr.cours.info.tp.ferroviaire.cartographie.models.CheminDeFer;
import fr.cours.info.tp.ferroviaire.cartographie.models.Gare;
import fr.cours.info.tp.ferroviaire.cartographie.models.Voie;

import java.util.List;

/**
 * API de la bibliothèque de cartographie du réseau ferroviaire.
 */
public interface CartographieService {

    /** Crée une gare avec son nombre de quais. */
    Gare creerGare(String nom, int nombreQuais);

    void modifierGare(Gare gare);

    void supprimerGare(Gare gare);

    /** Crée un chemin de fer reliant deux gares. */
    CheminDeFer creerCheminDeFer(Gare gareA, Gare gareB, double distance);

    void modifierCheminDeFer(CheminDeFer chemin);

    void supprimerCheminDeFer(CheminDeFer chemin);

    /** Associe un chemin de fer à une gare. */
    void associerGare(CheminDeFer chemin, Gare gare);

    /** Relie deux chemins de fer à la suite l'un de l'autre. */
    void associerChemins(CheminDeFer chemin1, CheminDeFer chemin2);

    /** Ajoute une voie à un chemin de fer. */
    Voie ajouterVoie(CheminDeFer chemin, int vitesseMax, String sens);

    void modifierVoie(Voie voie);

    void supprimerVoie(CheminDeFer chemin, Voie voie);

    /** Calcule la distance totale d'une succession de chemins de fer. */
    double calculerDistance(List<CheminDeFer> chemins);
}