package com.java.revenge.services;

import com.java.revenge.dto.MoodEntryDTO;
import com.java.revenge.models.MoodEntry;

import java.util.List;
import java.util.Optional;

public interface IMoodEntryService {
    List<MoodEntry> getEntries();
    MoodEntry            addEntry(MoodEntryDTO dto);
    Optional<MoodEntry> getEntry(Long id);
    void                 deleteEntry(Long id);
}
