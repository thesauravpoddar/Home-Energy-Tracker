package com.mcsp.deviceservice.Services;

import com.mcsp.deviceservice.Dto.DeviceDto;

public interface DeviceService {
    DeviceDto getDeviceById(Long id);

    DeviceDto createDevice(DeviceDto deviceDto);

    DeviceDto updateDevice(Long id, DeviceDto deviceDto);
}
