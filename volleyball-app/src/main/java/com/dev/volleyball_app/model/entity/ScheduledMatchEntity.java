package com.dev.volleyball_app.model.entity;

import com.dev.volleyball_app.model.enums.Status;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "scheduled_matches")
public class ScheduledMatchEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDateTime matchScheduledTime;

    private String location;

    private String firstTeam;

    private String secondTeam;

    @Enumerated(EnumType.STRING)
    private Status matchStatus;

    @ManyToOne
    @JoinColumn(name = "championship_id")
    private ChampionshipEntity championship;

}


