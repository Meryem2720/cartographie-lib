package fr.cours.info.tp.ferroviaire.cartographie.models;

/**
 * Représente une gare du réseau ferroviaire, identifiée par son nom
 * et disposant d'un nombre de quais.
 */
public class Gare {

    private int nombreQuais;
    private String nom;

    public int getNombreQuais() {
        return nombreQuais;
    }

    public void setNombreQuais(int nombreQuais) {
        this.nombreQuais = nombreQuais;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }
}
