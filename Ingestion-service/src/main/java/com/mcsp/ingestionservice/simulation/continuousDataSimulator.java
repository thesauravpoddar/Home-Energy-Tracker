package com.mcsp.ingestionservice.simulation;

import com.mcsp.ingestionservice.Dto.EnergyUsageDto;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.lang.management.MemoryType;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Random;

@Component
@Slf4j
@RequiredArgsConstructor
public class continuousDataSimulator implements CommandLineRunner {
    private final RestTemplate restTemplate = new RestTemplate();
    private final Random random = new Random();


    @Value("${simulation.requests-per-interval}")
    private int requestPerInterval;

    @Value("${simulation.ingestion-endpoint}")
    private String ingestionEndpoint;

    @Override
    public void run(String... args) throws Exception {
        log.info("Starting continuous data simulation...");
    }

    // this is the single thread that will send mock data to the ingestion service at a fixed interval
    // basically single data producer/simulator that will send data to the ingestion service at a fixed interval
    @Scheduled(fixedDelayString = "${simulation.interval-ms:}")
    public void sendMockData() {
        for (int i = 0; i < requestPerInterval; i++) {
            EnergyUsageDto dto = EnergyUsageDto.builder().
                    deviceId(random.nextLong(1, 6))
                    .consumeEnergy(Math.round(random.nextDouble(0.0, 2.0) * 100.0) / 100.0)
                    .timestamp(LocalDateTime
                            .now()
                            .atZone(ZoneId.systemDefault()).toInstant())
                    .build();
            try {
                HttpHeaders headers = new HttpHeaders();
                headers.setContentType(MediaType.APPLICATION_JSON);

                HttpEntity<EnergyUsageDto> request = new HttpEntity<>(dto, headers);
                restTemplate.postForEntity(ingestionEndpoint, request, void.class);
            } catch (Exception e) {
                log.error("Failed to send mock data: {}", e.getMessage());
            }
        }
    }
}
