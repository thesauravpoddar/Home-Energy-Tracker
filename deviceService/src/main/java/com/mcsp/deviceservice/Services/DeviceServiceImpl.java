package com.mcsp.deviceservice.Services;

import com.mcsp.deviceservice.Dto.DeviceDto;
import com.mcsp.deviceservice.Entity.Device;
import com.mcsp.deviceservice.Exception.DeviceNotFoundException;
import com.mcsp.deviceservice.Repos.DeviceRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class DeviceServiceImpl implements DeviceService {

    private final DeviceRepo deviceRepo;
    @Override
    public DeviceDto getDeviceById(Long id) {
        var device = deviceRepo.findById(id)
                 .orElseThrow(() -> new DeviceNotFoundException("Device not found"));
        return new DeviceDto(
                device.getId(),
                device.getName(),
                device.getType(),
                device.getLocation(),
                device.getUserId()
        );
    }

    @Override
    public DeviceDto createDevice(DeviceDto deviceDto) {
        if(deviceRepo.existsById(deviceDto.id())) {
            throw new RuntimeException("Device with this ID already exists");
        }
        var device = new Device(
                deviceDto.id(),
                deviceDto.name(),
                deviceDto.type(),
                deviceDto.location(),
                deviceDto.userId()
        );
        var savedDevice = deviceRepo.save(device);
        return new DeviceDto(
                savedDevice.getId(),
                savedDevice.getName(),
                savedDevice.getType(),
                savedDevice.getLocation(),
                savedDevice.getUserId()
        );
    }

    @Override
    public DeviceDto updateDevice(Long id, DeviceDto deviceDto) {
        Device deviceExists = deviceRepo.findById(id)
                .orElseThrow(() ->
                   new DeviceNotFoundException("device with this id does not exist")
                );

        deviceExists.setName(deviceDto.name());
        deviceExists.setType(deviceDto.type());
        deviceExists.setLocation(deviceDto.location());

        Device updatedDevice = deviceRepo.save(deviceExists);
        return new DeviceDto(
                updatedDevice.getId(),
                updatedDevice.getName(),
                updatedDevice.getType(),
                updatedDevice.getLocation(),
                updatedDevice.getUserId()
        );
    }
}
