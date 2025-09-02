package com.dev.volleyball_app.model.entity;

import com.dev.volleyball_app.model.enums.Gender;
import com.dev.volleyball_app.model.enums.ScheduleStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "championships")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ChampionshipEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String championshipName;

    private LocalDateTime registrationStartDateTime;

    private LocalDateTime registrationEndDateTime;

    private LocalDate startChampionship;

    private LocalDate endChampionship;

    @Enumerated(EnumType.STRING)
    private Gender gender;

    @Enumerated(EnumType.STRING)
    private ScheduleStatus scheduleStatus;

    @OneToMany(mappedBy = "championship", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ScheduledMatchEntity> scheduledMatchEntity;

//    @OneToMany(mappedBy = "championship", cascade = CascadeType.ALL, orphanRemoval = true)
//    private List<MatchResultEntity> matchResults;


    public static void main(String[] args) {
//        var client = MongoClients.create("mongodb://localhost:27017");
//        MongoDatabase db = client.getDatabase("volleyball");
//        MongoCollection<Document> collection = db.getCollection("match_results");
//
//        Document doc = new Document("firstTeam", "Team Alpha")
//                .append("secondTeam", "Team Beta")
//                .append("winner", "Team Alpha");
//
//        collection.insertOne(doc);
//        System.out.println("Inserted match result: " + doc.toJson());
//
//        client.close();
    }
}
