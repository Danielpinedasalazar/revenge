package com.java.revenge.services;

import com.java.revenge.Exceptions.NameException;
import com.java.revenge.dao.IMoodEntryDao;
import com.java.revenge.dto.MoodEntryDTO;
import com.java.revenge.models.MoodEntry;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class MoodEntryService implements IMoodEntryService {

    @Autowired
    private IMoodEntryDao moodDao;

    @Override public List<MoodEntry> getEntries() { return moodDao.findAll(); }

    @Override
    public MoodEntry addEntry(MoodEntryDTO dto) {
        moodDao.findByDate(dto.getDate())
                .ifPresent(m -> { throw new NameException("Ya existe entrada para esa fecha"); });

        MoodEntry me = MoodEntry.builder()
                .date(dto.getDate())
                .moodLevel(dto.getMoodLevel())
                .note(dto.getNote())
                .build();
        return moodDao.save(me);
    }

    @Override public Optional<MoodEntry> getEntry(Long id) { return moodDao.findById(id); }
    @Override public void deleteEntry(Long id)            { moodDao.deleteById(id);      }
}