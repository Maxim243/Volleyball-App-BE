package com.dev.volleyball_app.model.dto;

import lombok.Builder;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Builder
public record ChampionshipGenderMainDTO(Long championshipId,
                                        String championshipName,
                                        LocalDate startChampionship,
                                        LocalDate endChampionship,
                                        LocalDateTime registrationStartDateTime,
                                        LocalDateTime registrationEndDateTime) {
}
