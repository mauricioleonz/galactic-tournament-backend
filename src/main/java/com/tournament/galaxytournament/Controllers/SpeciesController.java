package com.tournament.galaxytournament.Controllers;

import com.tournament.galaxytournament.Entities.Species;
import com.tournament.galaxytournament.Repositories.SpeciesRepository;
import com.tournament.galaxytournament.Services.BattleService;
import org.springframework.web.bind.annotation.*;

import java.util.Comparator;
import java.util.List;

@RestController
@RequestMapping("/api/species")
@CrossOrigin
public class SpeciesController {

    private final SpeciesRepository repository;
    private final BattleService battleService;

    public SpeciesController(SpeciesRepository repository, BattleService battleService) {
        this.repository = repository;
        this.battleService = battleService;
    }

    @PostMapping
    public Species create(@RequestBody Species species) {
        return repository.save(species);
    }

    @GetMapping
    public List<Species> list() {
        return repository.findAll();
    }

    @PostMapping("/fight")
    public Species fight(@RequestParam Long id1, @RequestParam Long id2) {
        return battleService.fight(id1, id2);
    }

    @GetMapping("/ranking")
    public List<Species> ranking() {
        List<Species> list = repository.findAll();
        list.sort(Comparator.comparing(Species::getVictories).reversed());
        return list;
    }
}