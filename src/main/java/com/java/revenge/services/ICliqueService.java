package com.java.revenge.services;


import com.java.revenge.dto.CliqueDTO;
import com.java.revenge.models.Clique;

import java.util.List;
import java.util.Optional;

public interface ICliqueService {
    /* ---------- Lectura ---------- */
    List<CliqueDTO>      getCliques();            // todas en formato plano
    Optional<CliqueDTO>  getCliqueDTO(Long id);   // una en formato plano
    Optional<Clique>     getClique(Long id);      // entidad (uso interno)

    /* ---------- Escritura -------- */
    Clique addClique(CliqueDTO dto);
    void   deleteClique(Long id);

    /* ---------- Mapper ----------- */
    CliqueDTO toDTO(Clique c);
}
