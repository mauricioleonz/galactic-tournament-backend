package com.tournament.galaxytournament.Services;


import com.tournament.galaxytournament.Entities.Species;
import com.tournament.galaxytournament.Repositories.SpeciesRepository;
import org.springframework.stereotype.Service;

@Service
public class BattleService {

    private final SpeciesRepository repository;

    public BattleService(SpeciesRepository repository) {
        this.repository = repository;
    }

    public Species fight(Long id1, Long id2) {
        Species s1 = repository.findById(id1).orElseThrow();
        Species s2 = repository.findById(id2).orElseThrow();

        Species winner;

        if (s1.getPowerLevel() > s2.getPowerLevel()) {
            winner = s1;
        } else if (s2.getPowerLevel() > s1.getPowerLevel()) {
            winner = s2;
        } else {
            winner = s1.getName().compareToIgnoreCase(s2.getName()) <= 0 ? s1 : s2;
        }

        winner.setVictories(winner.getVictories() + 1);
        repository.update(winner);

        return winner;
    }
}