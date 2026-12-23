package fr.cours.info.tp.ferroviaire.cartographie.models;

import java.util.ArrayList;
import java.util.List;

/**
 * Représente un aiguillage, c'est-à-dire une jonction entre plusieurs voies
 * permettant aux trains de changer de voie.
 */
public class Aiguillage {

    private List<Voie> voies = new ArrayList<>();

    public List<Voie> getVoies() {
        return voies;
    }

    public void setVoies(List<Voie> voies) {
        this.voies = voies;
    }
}
