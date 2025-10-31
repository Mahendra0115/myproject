package com.healthcare.bean.controller;

import com.healthcare.bean.dto.PsychologistDto;
import com.healthcare.bean.model.Psychologist;
import com.healthcare.bean.service.PsychologistService;
import com.healthcare.bean.util.AppConstants;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/psychologists")
public class PsychologistController {

    private final PsychologistService service;

    public PsychologistController(PsychologistService service) {
        this.service = service;
    }

    @PostMapping("/create")
    public ResponseEntity<PsychologistDto> create(@RequestBody PsychologistDto dto) {
        PsychologistDto created = service.createPsychologist(dto);
        return ResponseEntity.ok(created); // or send AppConstants.PSYCHOLOGIST_CREATED as message if needed
    }

    @GetMapping("/all")
    public ResponseEntity<List<PsychologistDto>> getAll() {
        List<PsychologistDto> dtoList = service.getAll().stream()
                .map(service::convertToDto)
                .toList();
        return ResponseEntity.ok(dtoList);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable Long id) {
        Psychologist p = service.getById(id);
        if (p == null) {
            return ResponseEntity.status(404).body(AppConstants.PSYCHOLOGIST_NOT_FOUND + id);
        }
        return ResponseEntity.ok(service.convertToDto(p));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Psychologist> update(@PathVariable Long id, @RequestBody PsychologistDto dto) {
        return ResponseEntity.ok(service.update(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {
        service.deleteById(id);
        return ResponseEntity.ok(AppConstants.PSYCHOLOGIST_DELETED + id);
    }
}
