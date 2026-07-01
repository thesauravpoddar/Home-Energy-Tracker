package com.mcsp.deviceservice.Repos;

import com.mcsp.deviceservice.Entity.Device;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DeviceRepo extends JpaRepository<Device, Long> {
}
