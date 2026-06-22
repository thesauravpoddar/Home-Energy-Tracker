package com.mcsp.ingestionservice.Controller;

import com.mcsp.ingestionservice.Dto.EnergyUsageDto;
import com.mcsp.ingestionservice.Service.IngestionService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import static org.springframework.http.HttpStatus.CREATED;

@RestController
@RequestMapping("/api/v1/ingestion-service")
@RequiredArgsConstructor
public class IngestionServiceController {
    private final IngestionService ingestionService;

    @PostMapping("/ingest")
    @ResponseStatus(CREATED)
    public void ingestData(@RequestBody
                           EnergyUsageDto energyUsageDto) {
        ingestionService.ingestionEnergyUsage(energyUsageDto);

    }
}
