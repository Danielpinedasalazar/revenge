package com.java.revenge.dao;

import com.java.revenge.models.RevengePlan;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface IRevengePlanDao extends JpaRepository<RevengePlan, Long> {
    List<RevengePlan> findByBullyId(Long bullyId);
}
