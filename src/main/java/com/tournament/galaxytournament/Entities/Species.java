package com.tournament.galaxytournament.Entities;

import lombok.Data;

@Data
public class Species {

    private Long id;
    private String name;
    private Integer powerLevel;
    private String ability;
    private Integer victories = 0;
}