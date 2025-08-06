package com.java.revenge.dao;

import com.java.revenge.models.Media;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface IMediaDao extends JpaRepository<Media, Long> {
    List<Media> findByRevengePlanId(Long revengePlanId);
}

