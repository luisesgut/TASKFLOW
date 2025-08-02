package com.taskflow.repository;

import com.taskflow.model.Tarea;
import com.taskflow.model.enums.EstadoTarea;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TareaRepository extends JpaRepository<Tarea, Long> {
    List<Tarea> findByAsignadoAId(Long usuarioId);
    List<Tarea> findByEstado(EstadoTarea estado);
}
