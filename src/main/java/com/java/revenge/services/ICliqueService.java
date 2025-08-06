package com.java.revenge.services;


import com.java.revenge.dto.CliqueDTO;
import com.java.revenge.models.Clique;

import java.util.List;
import java.util.Optional;

public interface ICliqueService {
    List<CliqueDTO>      getCliques();
    Optional<CliqueDTO>  getCliqueDTO(Long id);
    Optional<Clique>     getClique(Long id);
    Clique addClique(CliqueDTO dto);
    void   deleteClique(Long id);
    CliqueDTO toDTO(Clique c);
}
