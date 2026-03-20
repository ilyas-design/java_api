package com.bibliotheque.service;

import com.bibliotheque.model.Livre;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Collectors;

// In-memory book storage and CRUD logic.
public class LivreService {

    private static final LivreService INSTANCE = new LivreService();

    private final Map<Long, Livre> livres = new ConcurrentHashMap<>();
    private final AtomicLong idGenerator = new AtomicLong(1);

    public static LivreService getInstance() {
        return INSTANCE;
    }

    private LivreService() {
        Livre livre1 = new Livre(1L, "Le Petit Prince", "Antoine de Saint-Exupéry", 1943, "978-2-07-061275-8", true);
        Livre livre2 = new Livre(2L, "L'Étranger", "Albert Camus", 1942, "978-2-07-036002-4", true);
        livres.put(1L, livre1);
        livres.put(2L, livre2);
        idGenerator.set(3);
    }

    public List<Livre> findAll() {
        return new ArrayList<>(livres.values());
    }

    public List<Livre> findByAuteur(String auteur) {
        if (auteur == null || auteur.isBlank()) {
            return findAll();
        }
        return livres.values().stream()
                .filter(l -> auteur.equalsIgnoreCase(l.getAuteur()))
                .collect(Collectors.toList());
    }

    public Livre findById(Long id) {
        return livres.get(id);
    }

    public Livre create(Livre livre) {
        Long id = idGenerator.getAndIncrement();
        livre.setId(id);
        livre.setDisponible(true);
        livres.put(id, livre);
        return livre;
    }

    public Livre update(Long id, Livre livre) {
        Livre existing = livres.get(id);
        if (existing == null) {
            return null;
        }
        livre.setId(id);
        livre.setDisponible(existing.isDisponible());
        livres.put(id, livre);
        return livre;
    }

    public boolean delete(Long id) {
        return livres.remove(id) != null;
    }
}
