package com.tournament.galaxytournament.Repositories;

import com.tournament.galaxytournament.Entities.Species;
import org.springframework.stereotype.Repository;

import java.util.*;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class SpeciesRepository {

    private Map<Long, Species> db = new HashMap<>();
    private AtomicLong idGenerator = new AtomicLong(1);

    public Species save(Species species) {
        species.setId(idGenerator.getAndIncrement());
        db.put(species.getId(), species);
        return species;
    }

    public List<Species> findAll() {
        return new ArrayList<>(db.values());
    }

    public Optional<Species> findById(Long id) {
        return Optional.ofNullable(db.get(id));
    }

    public void update(Species species) {
        db.put(species.getId(), species);
    }
}