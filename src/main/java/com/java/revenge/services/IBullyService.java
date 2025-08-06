package com.java.revenge.services;

import com.java.revenge.dto.BullyDTO;
import com.java.revenge.models.Bully;

import java.util.List;
import java.util.Optional;

public interface IBullyService {

    List<BullyDTO> getBullies();          // Todos como DTO
    Optional<Bully> getBullyById(Long id);
    Optional<Bully> getBullyByName(String name);
    Bully addBully(BullyDTO bullyDTO);
    void  deleteBully(Long id);
    BullyDTO toDTO(Bully bully);          // Mapper público
}