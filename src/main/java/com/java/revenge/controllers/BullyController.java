package com.java.revenge.controllers;

import com.java.revenge.dto.BullyDTO;
import com.java.revenge.models.Bully;
import com.java.revenge.services.IBullyService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/bullies")
public class BullyController {

    @Autowired
    private IBullyService bullyService;

    /* ----------- GET: todos (DTO) ---------------- */
    @GetMapping
    public List<BullyDTO> getAllBullies() {
        return bullyService.getBullies();
    }

    /* ----------- GET: por ID --------------------- */
    @GetMapping("/{id}")
    public ResponseEntity<Bully> getBullyById(@PathVariable Long id) {
        return bullyService.getBullyById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    /* ----------- POST: crear --------------------- */
    @PostMapping
    public ResponseEntity<BullyDTO> createBully(@Valid @RequestBody BullyDTO dto) {
        Bully created = bullyService.addBully(dto);
        return ResponseEntity
                .created(URI.create("/api/bullies/" + created.getId()))
                .body(bullyService.toDTO(created));
    }

    /* ----------- DELETE: eliminar ---------------- */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBully(@PathVariable Long id) {
        bullyService.deleteBully(id);
        return ResponseEntity.noContent().build();
    }
}