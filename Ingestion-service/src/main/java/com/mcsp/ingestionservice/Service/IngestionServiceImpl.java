package com.mcsp.ingestionservice.Service;

import com.mcsp.ingestionservice.Dto.EnergyUsageDto;
import com.mcsp.kafka.event.EnergyUsageEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class IngestionServiceImpl implements IngestionService{

    private final KafkaTemplate<String, EnergyUsageEvent> kafkaTemplate;

    public void ingestionEnergyUsage(EnergyUsageDto dto) {
        EnergyUsageEvent event = EnergyUsageEvent.builder()
                .deviceId(dto.deviceId())
                .consumeEnergy(dto.consumeEnergy())
                .timestamp(dto.timestamp())
                .build();

        kafkaTemplate.send("energy-usage", event);

    }
}
