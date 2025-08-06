package com.java.revenge.controllers;

import com.java.revenge.dto.CliqueDTO;
import com.java.revenge.models.Clique;
import com.java.revenge.services.ICliqueService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/cliques")
public class CliqueController {

    @Autowired
    private ICliqueService cliqueService;

    /* -------- GET: todos -------- */
    @GetMapping
    public List<CliqueDTO> getAllCliques() {
        return cliqueService.getCliques();
    }

    /* -------- GET: por ID ------- */
    @GetMapping("/{id}")
    public ResponseEntity<CliqueDTO> getClique(@PathVariable Long id) {
        return cliqueService.getCliqueDTO(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    /* -------- POST: crear ------- */
    @PostMapping
    public ResponseEntity<CliqueDTO> createClique(@Valid @RequestBody CliqueDTO dto) {
        Clique created = cliqueService.addClique(dto);
        return ResponseEntity
                .created(URI.create("/api/cliques/" + created.getId()))
                .body(cliqueService.toDTO(created));
    }

    /* -------- DELETE: eliminar -- */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteClique(@PathVariable Long id) {
        cliqueService.deleteClique(id);
        return ResponseEntity.noContent().build();
    }
}