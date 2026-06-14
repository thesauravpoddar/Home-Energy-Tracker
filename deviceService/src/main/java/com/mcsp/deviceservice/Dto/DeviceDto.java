package com.mcsp.deviceservice.Dto;

import com.mcsp.deviceservice.model.DeviceType;

public record DeviceDto(
        Long id,
        String name,
        DeviceType type,
        String location,
        Long userId
) {
}
