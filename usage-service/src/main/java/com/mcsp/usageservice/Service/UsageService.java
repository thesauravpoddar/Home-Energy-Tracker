package com.mcsp.usageservice.Service;

import com.mcsp.kafka.event.EnergyUsageEvent;

public interface UsageService {
    public void energyUsageEvent(EnergyUsageEvent event);
}
