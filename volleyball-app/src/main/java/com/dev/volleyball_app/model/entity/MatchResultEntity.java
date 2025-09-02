package com.dev.volleyball_app.model.entity;

import jakarta.persistence.*;
import lombok.Builder;
import lombok.Data;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;

@Data
@Builder
@Document(collection = "match_results")
public class MatchResultEntity {

    @Id
    private Long id;

    private String firstTeam;

    private String secondTeam;

    private LocalDateTime matchResultDate;

    private String winner;

    private LocalTime matchDuration;

    private List<SetScoreEntity> setScores;

    private String championshipId;
}
