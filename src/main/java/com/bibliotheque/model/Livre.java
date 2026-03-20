package com.bibliotheque.model;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.validation.constraints.NotBlank;

// Book entity model.
public class Livre {

    private Long id;

    @NotBlank(message = "Title is required")
    private String titre;

    @NotBlank(message = "Author is required")
    private String auteur;

    private Integer anneePublication;

    private String isbn;

    private boolean disponible = true;

    public Livre() {
    }

    public Livre(Long id, String titre, String auteur, Integer anneePublication, String isbn, boolean disponible) {
        this.id = id;
        this.titre = titre;
        this.auteur = auteur;
        this.anneePublication = anneePublication;
        this.isbn = isbn;
        this.disponible = disponible;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitre() {
        return titre;
    }

    public void setTitre(String titre) {
        this.titre = titre;
    }

    public String getAuteur() {
        return auteur;
    }

    public void setAuteur(String auteur) {
        this.auteur = auteur;
    }

    @JsonProperty("anneePublication")
    @JsonAlias("annee")
    public Integer getAnneePublication() {
        return anneePublication;
    }

    @JsonAlias("annee")
    public void setAnneePublication(Integer anneePublication) {
        this.anneePublication = anneePublication;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public boolean isDisponible() {
        return disponible;
    }

    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }
}
