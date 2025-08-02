package com.taskflow.service;

import com.taskflow.model.Tarea;
import java.util.List;

public interface TareaService {
    Tarea crearTarea(Tarea tarea);
    Tarea actualizarTarea(Long id, Tarea tarea);
    void eliminarTarea(Long id);
    Tarea obtenerPorId(Long id);
    List<Tarea> listarTodas();
    List<Tarea> listarPorUsuario(Long usuarioId);
}
