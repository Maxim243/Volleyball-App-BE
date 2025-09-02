package com.dev.volleyball_app.controller;

import com.dev.volleyball_app.model.dto.ChampionshipGenderMainDTO;
import com.dev.volleyball_app.model.enums.Gender;
import com.dev.volleyball_app.model.enums.ScheduleStatus;
import com.dev.volleyball_app.service.ChampionshipService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/championships")
@RequiredArgsConstructor
public class ChampionshipController {

    private final ChampionshipService championshipService;

    @GetMapping
    public ResponseEntity<List<ChampionshipGenderMainDTO>> getAllChampionShipsByGender(@RequestParam(name = "scheduleStatus") ScheduleStatus scheduleStatus,
            @RequestParam(name = "gender") Gender gender) {
        return ResponseEntity.ok(championshipService.findAllChampionshipsByScheduleStatusAndGender(scheduleStatus, gender));
    }
}
