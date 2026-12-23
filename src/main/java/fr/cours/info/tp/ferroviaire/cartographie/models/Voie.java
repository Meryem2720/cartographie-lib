package fr.cours.info.tp.ferroviaire.cartographie.models;

/**
 * Représente une voie du réseau, sur laquelle circule les trains dans un sens
 * unique et à une vitesse maximale donnée.
 */
public class Voie {

    private Integer vitesseMax;
    private String sens;

    public Integer getVitesseMax() {
        return vitesseMax;
    }

    public void setVitesseMax(Integer vitesseMax) {
        this.vitesseMax = vitesseMax;
    }

    public String getSens() {
        return sens;
    }

    public void setSens(String sens) {
        this.sens = sens;
    }
}
