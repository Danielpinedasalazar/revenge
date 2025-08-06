package com.java.revenge.dao;

import com.java.revenge.models.Clique;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ICliqueDao extends JpaRepository<Clique, Long> {
    Optional<Clique> findByName(String name);
}
