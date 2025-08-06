package com.java.revenge.controllers;

import com.java.revenge.dto.MoodEntryDTO;
import com.java.revenge.models.MoodEntry;
import com.java.revenge.services.IMoodEntryService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/mood")
public class MoodEntryController {

    @Autowired
    private IMoodEntryService service;

    @GetMapping
    public List<MoodEntry> getAll(){
        return service.getEntries();
    }
    @PostMapping
    public MoodEntry create(@Valid @RequestBody MoodEntryDTO d){
        return service.addEntry(d);
    }
    @GetMapping("/{id}")
    public Optional<MoodEntry> get(@PathVariable Long id){
        return service.getEntry(id);
    }
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id){
        service.deleteEntry(id);
    }
}