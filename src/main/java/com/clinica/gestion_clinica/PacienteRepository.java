package com.clinica.gestion_clinica; // Asegúrate que sea el mismo paquete que tu entidad

import org.springframework.data.jpa.repository.JpaRepository;

public interface PacienteRepository extends JpaRepository<Paciente, Long> {

}
