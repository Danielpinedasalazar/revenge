package com.java.revenge.dao;

import com.java.revenge.enums.Roles;
import com.java.revenge.models.Bully;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface IBullyDao extends JpaRepository<Bully, Long> {
    Optional<Bully> findBullyByName(String name);
}
