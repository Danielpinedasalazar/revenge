package com.java.revenge.controllers;

import com.java.revenge.dto.RevengePlanDTO;
import com.java.revenge.enums.Success;
import com.java.revenge.models.RevengePlan;
import com.java.revenge.services.IRevengePlanService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/revenge-plans")
public class RevengePlanController {

    @Autowired
    private IRevengePlanService planService;

    @GetMapping
    public List<RevengePlanDTO> getAll() {
        return planService.getPlans();
    }

    @GetMapping("/bully/{bullyId}")
    public List<RevengePlanDTO> getByBully(@PathVariable Long bullyId) {
        return planService.getPlansByBully(bullyId);
    }

    @GetMapping("/{id}")
    public ResponseEntity<RevengePlanDTO> getPlan(@PathVariable Long id) {
        return planService.getPlanDTO(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
//
    @PostMapping
    public ResponseEntity<RevengePlanDTO> create(@Valid @RequestBody RevengePlanDTO dto) {
        RevengePlanDTO created = planService.addPlan(dto);
        return ResponseEntity
                .created(URI.create("/api/revenge-plans/" + created.getId()))
                .body(created);
    }

    @PatchMapping("/{id}/execute")
    public ResponseEntity<Void> setExecuted(@PathVariable Long id,
                                            @RequestParam boolean executed,
                                            @RequestParam Success successLevel) {
        planService.markExecuted(id, executed, successLevel);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        planService.deletePlan(id);
        return ResponseEntity.noContent().build();
    }
}
