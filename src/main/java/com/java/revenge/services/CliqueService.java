package com.java.revenge.services;

import com.java.revenge.Exceptions.NameException;
import com.java.revenge.dao.ICliqueDao;
import com.java.revenge.dto.CliqueDTO;
import com.java.revenge.models.Clique;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CliqueService implements ICliqueService {

    @Autowired
    private ICliqueDao cliqueDao;

    /* ---------- Mapper ---------- */
    @Override
    public CliqueDTO toDTO(Clique c) {
        return CliqueDTO.builder()
                .name(c.getName())
                .description(c.getDescription())
                .build();
    }

    /* ---------- Lectura ---------- */
    @Override
    public List<CliqueDTO> getCliques() {
        return cliqueDao.findAll()
                .stream()
                .map(this::toDTO)
                .toList();
    }

    @Override
    public Optional<CliqueDTO> getCliqueDTO(Long id) {
        return cliqueDao.findById(id).map(this::toDTO);
    }

    @Override
    public Optional<Clique> getClique(Long id) {
        return cliqueDao.findById(id);
    }

    /* ---------- Escritura -------- */
    @Override
    public Clique addClique(CliqueDTO dto) {

        cliqueDao.findByName(dto.getName())
                .ifPresent(c -> { throw new NameException("Clique repetida"); });

        Clique c = new Clique();
        c.setName(dto.getName());
        c.setDescription(dto.getDescription());
        return cliqueDao.save(c);
    }

    @Override
    public void deleteClique(Long id) {
        cliqueDao.deleteById(id);
    }
}