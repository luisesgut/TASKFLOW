package com.taskflow.service.impl;

import com.taskflow.model.Tarea;
import com.taskflow.repository.TareaRepository;
import com.taskflow.service.TareaService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.taskflow.exception.RecursoNoEncontradoException;


import java.util.List;

@Service
@RequiredArgsConstructor
public class TareaServiceImpl implements TareaService {

    private final TareaRepository tareaRepository;

    @Override
    public Tarea crearTarea(Tarea tarea) {
        return tareaRepository.save(tarea);
    }

    @Override
    public Tarea actualizarTarea(Long id, Tarea tarea) {
        Tarea existente = tareaRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("No se puede actualizar. Tarea con ID " + id + " no existe"));
        tarea.setId(id);
        return tareaRepository.save(tarea);
    }


    @Override
    public void eliminarTarea(Long id) {
        if (!tareaRepository.existsById(id)) {
            throw new RecursoNoEncontradoException("No se puede eliminar. Tarea con ID " + id + " no existe");
        }
        tareaRepository.deleteById(id);
    }


    @Override
    public Tarea obtenerPorId(Long id) {
        return tareaRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Tarea no encontrada con ID: " + id));
    }


    @Override
    public List<Tarea> listarTodas() {
        return tareaRepository.findAll();
    }

    @Override
    public List<Tarea> listarPorUsuario(Long usuarioId) {
        return tareaRepository.findByAsignadoAId(usuarioId);
    }
}
