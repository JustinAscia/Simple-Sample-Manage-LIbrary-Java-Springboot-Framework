package com.example.progetto_1;

import jakarta.persistence.Entity; // Indica che questa classe è una tabella del database
import jakarta.persistence.GeneratedValue; // L'ID verrà generato automaticamente
import jakarta.persistence.Id; // Definisce l'ID come chiave primaria

@Entity 
public class Book {
    @Id 
    @GeneratedValue 
    private Long id;
    
    private String title;
    private String author;
    private int publicationYear;

    // --- Costruttore Vuoto (obbligatorio per JPA) ---
    public Book(Long id, String title, String author, int publicationYear ) {
        this.title = title;
        this.author = author;
        this.publicationYear = publicationYear;
    }

    // --- Getter e Setter ---
    // (Sono necessari per permettere a Spring di leggere e scrivere i dati)
    
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public int getPublicationYear() {
        return publicationYear;
    }

    public void setPublicationYear(int publicationYear) {
        this.publicationYear = publicationYear;
    }
}
