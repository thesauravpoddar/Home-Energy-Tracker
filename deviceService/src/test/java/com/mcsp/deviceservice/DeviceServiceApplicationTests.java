package com.mcsp.deviceservice;

import com.mcsp.deviceservice.Entity.Device;
import com.mcsp.deviceservice.Repos.DeviceRepo;
import com.mcsp.deviceservice.model.DeviceType;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
@Slf4j
@RequiredArgsConstructor
class DeviceServiceApplicationTests {

    public static final int NUMBER_OF_DEVICES = 100;
    private final DeviceRepo deviceRepo;

    @Test
    void contextLoads() {
    }

    @Test
    void createDevices() {
        for (int i = 0; i < NUMBER_OF_DEVICES; i++) {
            var device = Device.builder()
                    .name("Device " + i)
                    .type(DeviceType.values()[i % DeviceType.values().length])
                    .location("location" + ((i / 3) + 1))
                    .userId((long)(i / 10) + 1)
                    .build();
            deviceRepo.save(device);
        }
    }
}
