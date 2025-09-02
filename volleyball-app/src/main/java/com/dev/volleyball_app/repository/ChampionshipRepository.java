package com.dev.volleyball_app.repository;

import com.dev.volleyball_app.model.entity.ChampionshipEntity;
import com.dev.volleyball_app.model.enums.Gender;
import com.dev.volleyball_app.model.enums.ScheduleStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ChampionshipRepository extends JpaRepository<ChampionshipEntity, Long> {
    List<ChampionshipEntity> findByScheduleStatusAndGender(ScheduleStatus scheduleStatus, Gender gender);

}
