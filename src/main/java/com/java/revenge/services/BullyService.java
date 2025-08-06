package com.java.revenge.services;

import com.java.revenge.dao.IBullyDao;
import com.java.revenge.dao.ICliqueDao;
import com.java.revenge.dto.BullyDTO;
import com.java.revenge.Exceptions.NameException;
import com.java.revenge.models.Bully;
import com.java.revenge.models.Clique;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BullyService implements IBullyService {

    @Autowired
    private IBullyDao bullyDao;

    @Autowired
    private ICliqueDao cliqueDao;

    /* ========== MAPPERS ========== */
    @Override
    public BullyDTO toDTO(Bully b) {
        return BullyDTO.builder()
                .name(b.getName())
                .nickname(b.getNickname())
                .highSchoolRole(b.getHighSchoolRole())
                .cliqueId(b.getClique().getId())
                .bullyingReason(b.getBullyingReason())
                .levelOfAnnoyance(b.getLevelOfAnnoyance())
                .build();
    }

    /* ========== OPERACIONES LECTURA ========== */
    @Override
    public List<BullyDTO> getBullies() {
        return bullyDao.findAll()
                .stream()
                .map(this::toDTO)
                .toList();
    }

    @Override
    public Optional<Bully> getBullyById(Long id) {
        return bullyDao.findById(id);
    }

    @Override
    public Optional<Bully> getBullyByName(String name) {
        return bullyDao.findBullyByName(name);
    }

    /* ========== OPERACIONES ESCRITURA ========== */
    @Override
    public Bully addBully(BullyDTO dto) {

        bullyDao.findBullyByName(dto.getName())
                .ifPresent(b -> { throw new NameException("Ya existe un bully con ese nombre."); });

        Clique clique = cliqueDao.findById(dto.getCliqueId())
                .orElseThrow(() -> new IllegalArgumentException("Clique no encontrada"));

        Bully bully = new Bully();
        bully.setName(dto.getName());
        bully.setNickname(dto.getNickname());
        bully.setHighSchoolRole(dto.getHighSchoolRole());
        bully.setBullyingReason(dto.getBullyingReason());
        bully.setLevelOfAnnoyance(dto.getLevelOfAnnoyance());
        bully.setClique(clique);

        return bullyDao.save(bully);
    }

    @Override
    public void deleteBully(Long id) {
        bullyDao.deleteById(id);
    }
}