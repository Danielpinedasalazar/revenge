package com.java.revenge.dao;


import com.java.revenge.models.MoodEntry;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.Optional;

public interface IMoodEntryDao extends JpaRepository<MoodEntry, Long> {
    Optional<MoodEntry> findByDate(LocalDate date);
}
