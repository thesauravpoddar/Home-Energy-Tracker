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

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Random;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadPoolExecutor;

@Component
@Slf4j
public class ParallelDataSimulator implements CommandLineRunner {

    @Value("${simulation.parallel-threads}")
    private int parallelThreads;

    @Value("${simulation.requests-per-interval}")
    private int requestPerInterval;

    @Value("${simulation.ingestion-endpoint}")
    private String ingestionEndpoint;

    private final Random random = new Random();
     private final RestTemplate restTemplate = new RestTemplate();

    private final ExecutorService executorService;

    public ParallelDataSimulator() {
        this.executorService = Executors.newCachedThreadPool();
    }

    @Override
    public void run(String... args) throws Exception {
        log.info("Starting parallel data simulation...");
        // we do not know how many threads we will need, so we will use a fixed thread pool with a large number of threads
        // we will use the same continuousDataSimulator class to send mock data to the ingestion service
        // implementing thread count
        ((ThreadPoolExecutor)executorService).setCorePoolSize(parallelThreads);

    }

    @Scheduled(fixedRateString = "${simulation.interval-ms:}")
    public void sendMockData() {
        int batchSize = requestPerInterval / parallelThreads;
        int remainder = requestPerInterval % parallelThreads;
        for (int i = 0; i < parallelThreads; i++) {
            int requestForThread = batchSize + (i < remainder ? 1: 0);
            executorService.submit(
                    () -> {
                        for (int j = 0; j < requestForThread; j++) {
                            EnergyUsageDto dto = EnergyUsageDto.builder()
                                    .deviceId(random.nextLong(1, 6))
                                    .consumeEnergy(Math.round(random.nextDouble(0.0, 2.0) * 100.0) / 100.0)
                                    .timestamp(
                                            LocalDateTime.now()
                                                    .atZone(ZoneId.systemDefault()).toInstant()
                                    )
                                    .build();
                            try {
                                HttpHeaders headers = new HttpHeaders();
                                headers.setContentType(MediaType.APPLICATION_JSON);
                                HttpEntity<EnergyUsageDto> request = new HttpEntity<>(dto, headers);
                                restTemplate.postForEntity(ingestionEndpoint, request, Void.class);
                            } catch (Exception e) {
                                log.error("Failed to send mock data: {}", e.getMessage());
                            }
                        }
                    }
            );
        }
    }
    public void shutdown() {
        executorService.shutdown();
        log.info("Parallel data simulation stopped.");
    }
}
