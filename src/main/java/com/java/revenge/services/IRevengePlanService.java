package com.java.revenge.services;

import com.java.revenge.dto.RevengePlanDTO;
import com.java.revenge.enums.Success;
import com.java.revenge.models.RevengePlan;

import java.util.List;
import java.util.Optional;

public interface IRevengePlanService {

    List<RevengePlanDTO> getPlans();
    List<RevengePlanDTO> getPlansByBully(Long bullyId);
    Optional<RevengePlanDTO> getPlanDTO(Long id);

    RevengePlanDTO addPlan(RevengePlanDTO dto);
    void markExecuted(Long id, boolean executed, Success level);
    void  deletePlan(Long id);

    RevengePlanDTO toDTO(com.java.revenge.models.RevengePlan p);
}