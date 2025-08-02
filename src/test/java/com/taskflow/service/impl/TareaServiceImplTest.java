package com.taskflow.service.impl;

import com.taskflow.model.Tarea;
import com.taskflow.model.Usuario;
import com.taskflow.model.enums.EstadoTarea;
import com.taskflow.model.enums.Prioridad;
import com.taskflow.repository.TareaRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class TareaServiceImplTest {

    @Mock
    private TareaRepository tareaRepository;

    @InjectMocks
    private TareaServiceImpl tareaService;

    private Usuario usuario;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        usuario = Usuario.builder()
                .id(1L)
                .nombre("Luis")
                .correo("luis@gmail.com")
                .contrasena("123")
                .rol(null)
                .activo(true)
                .build();
    }

    @Test
    void crearTarea_deberiaGuardarYRetornarTarea() {
        Tarea tarea = Tarea.builder()
                .titulo("Prueba")
                .descripcion("Test")
                .fechaInicio(LocalDate.now())
                .fechaFin(LocalDate.now().plusDays(3))
                .prioridad(Prioridad.ALTA)
                .estado(EstadoTarea.PENDIENTE)
                .asignadoA(usuario)
                .build();

        when(tareaRepository.save(any(Tarea.class))).thenReturn(tarea);

        Tarea resultado = tareaService.crearTarea(tarea);

        assertNotNull(resultado);
        assertEquals("Prueba", resultado.getTitulo());
        verify(tareaRepository).save(tarea);
    }

    @Test
    void obtenerPorId_deberiaRetornarTareaSiExiste() {
        Tarea tarea = Tarea.builder().id(1L).titulo("Algo").asignadoA(usuario).build();

        when(tareaRepository.findById(1L)).thenReturn(Optional.of(tarea));

        Tarea resultado = tareaService.obtenerPorId(1L);

        assertNotNull(resultado);
        assertEquals(1L, resultado.getId());
        verify(tareaRepository).findById(1L);
    }

    @Test
    void obtenerPorId_deberiaLanzarExcepcionSiNoExiste() {
        when(tareaRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(RuntimeException.class, () -> tareaService.obtenerPorId(99L));

        verify(tareaRepository).findById(99L);
    }

    @Test
    void listarTodas_deberiaRetornarListaDeTareas() {
        Tarea tarea1 = Tarea.builder().id(1L).titulo("T1").asignadoA(usuario).build();
        Tarea tarea2 = Tarea.builder().id(2L).titulo("T2").asignadoA(usuario).build();

        when(tareaRepository.findAll()).thenReturn(List.of(tarea1, tarea2));

        List<Tarea> resultado = tareaService.listarTodas();

        assertEquals(2, resultado.size());
        verify(tareaRepository).findAll();
    }
}



