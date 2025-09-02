package com.dev.volleyball_app.model.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

//@Entity
//@Table(name = "set_scores")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SetScoreEntity {

//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private int setNumber;    // 1, 2, 3, (4, 5 if indoor)

    private int firstTeamPoints;

    private int secondTeamPoints;

//    @ManyToOne
//    @JoinColumn(name = "match_result_id")
//    private MatchResultEntity matchResult;
}

