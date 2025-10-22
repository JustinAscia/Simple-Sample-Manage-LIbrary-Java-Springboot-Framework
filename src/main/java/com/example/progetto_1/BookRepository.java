
package com.example.progetto_1;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

// L'annotazione RepositoryRestResource dice a Spring di esporre questa
// interfaccia come API REST all'indirizzo /books
@RepositoryRestResource(collectionResourceRel = "books", path = "books")
public interface BookRepository extends JpaRepository<Book, Long> {
    
    // Non devi scrivere nulla qui!
    // Ereditando da JpaRepository, ottieni automaticamente metodi come:
    // save(), findById(), findAll(), delete()
    
}