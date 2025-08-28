package com.toadev.timezone.controllers;

import com.toadev.timezone.dtos.TimezoneDto;
import com.toadev.timezone.repositories.TimezoneRepository;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@AllArgsConstructor
public class TimezoneController {
    private final TimezoneRepository timezoneRepository;


    public Iterable<TimezoneDto> getAllTimezones() {
        return timezoneRepository.findAll()
                .stream()
                .map(item -> new TimezoneDto(item.getId(), item.getZoneCode(), item.getLabel()))
                .toList();
    };

    public ResponseEntity<TimezoneDto> getTimezoneById(Long id) {
        var timezone = timezoneRepository.findById(id).orElse(null);
        if (timezone == null) {
            return ResponseEntity.notFound().build();
        }
        var timezoneDto = new TimezoneDto(id, timezone.getZoneCode(), timezone.getLabel());
        return ResponseEntity.ok(timezoneDto);
    }


}
