package com.dev.volleyball_app.model.converter;

import com.dev.volleyball_app.model.dto.ChampionshipGenderMainDTO;
import com.dev.volleyball_app.model.entity.ChampionshipEntity;
import org.springframework.core.convert.converter.Converter;
import org.springframework.stereotype.Component;

@Component
public class ChampionshipGenderMainDTOConverter implements Converter<ChampionshipEntity, ChampionshipGenderMainDTO> {

    @Override
    public ChampionshipGenderMainDTO convert(ChampionshipEntity championshipEntity) {
        return ChampionshipGenderMainDTO
                .builder()
                .championshipId(championshipEntity.getId())
                .championshipName(championshipEntity.getChampionshipName())
                .startChampionship(championshipEntity.getStartChampionship())
                .endChampionship(championshipEntity.getEndChampionship())
                .registrationStartDateTime(championshipEntity.getRegistrationStartDateTime())
                .registrationEndDateTime(championshipEntity.getRegistrationEndDateTime())
                .build();
    }
}
