package com.java.revenge.controllers;

import com.java.revenge.dto.MediaDTO;
import com.java.revenge.models.Media;
import com.java.revenge.services.IMediaService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/media")
public class MediaController {

    @Autowired
    private IMediaService mediaService;

    @GetMapping("/plan/{planId}")
    public List<MediaDTO> getByPlan(@PathVariable Long planId) {
        return mediaService.getMediaByPlan(planId);
    }

    @GetMapping("/{id}")
    public MediaDTO getMedia(@PathVariable Long id) {
        return mediaService.getMedia(id);
    }

    @PostMapping
    public ResponseEntity<MediaDTO> create(@Valid @RequestBody MediaDTO dto) {
        MediaDTO created = mediaService.addMedia(dto);   // usa el campo
        return ResponseEntity
                .created(URI.create("/api/media/" + created.getId()))
                .body(created);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        mediaService.deleteMedia(id);                     // misma referencia
        return ResponseEntity.noContent().build();
    }
}