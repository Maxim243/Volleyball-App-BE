package com.dev.volleyball_app.service;

import com.dev.volleyball_app.model.dto.ChampionshipGenderMainDTO;
import com.dev.volleyball_app.model.enums.Gender;
import com.dev.volleyball_app.model.enums.ScheduleStatus;

import java.util.List;

public interface ChampionshipService {

    List<ChampionshipGenderMainDTO> findAllChampionshipsByScheduleStatusAndGender(ScheduleStatus scheduleStatus, Gender gender);

}
