package com.java.revenge.services;

import com.java.revenge.dao.IBullyDao;
import com.java.revenge.dao.IRevengePlanDao;
import com.java.revenge.dto.RevengePlanDTO;
import com.java.revenge.enums.Success;
import com.java.revenge.models.Bully;
import com.java.revenge.models.RevengePlan;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class RevengePlanService implements IRevengePlanService {

    @Autowired private IRevengePlanDao planDao;
    @Autowired private IBullyDao       bullyDao;

    /* ---------- Mapper ---------- */
    @Override
    public RevengePlanDTO toDTO(RevengePlan p) {
        return RevengePlanDTO.builder()
                .id(p.getId())
                .title(p.getTitle())
                .description(p.getDescription())
                .bullyId(p.getBully().getId())
                .datePlanned(p.getDatePlanned())
                .isExecuted(p.getIsExecuted())
                .successLevel(p.getSuccessLevel())
                .build();
    }

    /* ---------- Lectura ---------- */
    @Override
    public List<RevengePlanDTO> getPlans() {
        return planDao.findAll().stream().map(this::toDTO).toList();
    }

    @Override
    public List<RevengePlanDTO> getPlansByBully(Long bullyId) {
        return planDao.findByBullyId(bullyId).stream().map(this::toDTO).toList();
    }

    @Override
    public Optional<RevengePlanDTO> getPlanDTO(Long id) {
        return planDao.findById(id).map(this::toDTO);
    }

    /* ---------- Escritura -------- */
    @Override
    public RevengePlanDTO addPlan(RevengePlanDTO dto) {

        Bully bully = bullyDao.findById(dto.getBullyId())
                .orElseThrow(() -> new IllegalArgumentException("Bully no encontrado"));

        RevengePlan p = new RevengePlan();
        p.setTitle(dto.getTitle());
        p.setDescription(dto.getDescription());
        p.setDatePlanned(dto.getDatePlanned());
        p.setBully(bully);
        p.setIsExecuted(false);

        return toDTO(planDao.save(p));
    }

    @Override
    public void markExecuted(Long id, boolean executed, Success level) {
        RevengePlan p = planDao.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Plan no encontrado"));

        p.setIsExecuted(executed);
        p.setSuccessLevel(level);
        planDao.save(p);
    }

    @Override
    public void deletePlan(Long id) {
        planDao.deleteById(id);
    }
}