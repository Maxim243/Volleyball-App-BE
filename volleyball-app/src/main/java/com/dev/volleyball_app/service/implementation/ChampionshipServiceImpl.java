package com.dev.volleyball_app.service.implementation;

import com.dev.volleyball_app.exception.NoChampionshipAvailableException;
import com.dev.volleyball_app.exception.type.ExceptionType;
import com.dev.volleyball_app.model.dto.ChampionshipGenderMainDTO;
import com.dev.volleyball_app.model.entity.ChampionshipEntity;
import com.dev.volleyball_app.model.enums.Gender;
import com.dev.volleyball_app.model.enums.ScheduleStatus;
import com.dev.volleyball_app.repository.ChampionshipRepository;
import com.dev.volleyball_app.service.ChampionshipService;
import lombok.RequiredArgsConstructor;
import org.springframework.core.convert.ConversionService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ChampionshipServiceImpl implements ChampionshipService {

    private final ChampionshipRepository championshipRepository;

    private final ConversionService conversionService;

    public List<ChampionshipGenderMainDTO> findAllChampionshipsByScheduleStatusAndGender(ScheduleStatus scheduleStatus, Gender gender) {
        List<ChampionshipEntity> championshipEntityList = championshipRepository.findByScheduleStatusAndGender(scheduleStatus, gender);

        if (championshipEntityList.isEmpty()) {
            throw new NoChampionshipAvailableException(ExceptionType.NO_AVAILABLE_CHAMPIONSHIPS_FOUND);
        }

        return championshipEntityList
                .stream()
                .map((championshipEntity) -> conversionService.convert(championshipEntity, ChampionshipGenderMainDTO.class))
                .collect(Collectors.toList());
    }
}
