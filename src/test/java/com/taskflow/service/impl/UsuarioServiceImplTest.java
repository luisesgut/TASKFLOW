package com.taskflow.service.impl;

import com.taskflow.model.Usuario;
import com.taskflow.model.enums.Rol;
import com.taskflow.repository.UsuarioRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;
import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class UsuarioServiceImplTest {

    @Mock
    private UsuarioRepository usuarioRepository;

    @InjectMocks
    private UsuarioServiceImpl usuarioService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void crearUsuario_deberiaGuardarYRetornarUsuario() {
        // Arrange
        Usuario usuario = Usuario.builder()
                .nombre("Luis")
                .correo("luis@test.com")
                .contrasena("123456")
                .rol(Rol.LIDER)
                .activo(true)
                .build();

        when(usuarioRepository.save(any(Usuario.class))).thenAnswer(invocation -> {
            Usuario u = invocation.getArgument(0);
            u.setId(1L);
            u.setFechaCreacion(LocalDateTime.now());
            return u;
        });

        // Act
        Usuario resultado = usuarioService.crearUsuario(usuario);

        // Assert
        assertNotNull(resultado.getId());
        assertEquals("Luis", resultado.getNombre());
        assertNotNull(resultado.getFechaCreacion());
        verify(usuarioRepository, times(1)).save(any(Usuario.class));
    }

    @Test
    void obtenerUsuarioPorId_deberiaRetornarUsuarioCuandoExiste() {
        // Arrange
        Long id = 1L;
        Usuario usuario = Usuario.builder()
                .id(id)
                .nombre("Luis")
                .correo("luis@test.com")
                .contrasena("123456")
                .rol(Rol.LIDER)
                .activo(true)
                .fechaCreacion(LocalDateTime.now())
                .build();

        when(usuarioRepository.findById(id)).thenReturn(java.util.Optional.of(usuario));

        // Act
        Usuario resultado = usuarioService.obtenerUsuarioPorId(id);

        // Assert
        assertEquals(id, resultado.getId());
        assertEquals("Luis", resultado.getNombre());
        verify(usuarioRepository).findById(id);
    }



}
