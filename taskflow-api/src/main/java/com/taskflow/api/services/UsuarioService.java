package com.taskflow.api.services;

import com.taskflow.api.dto.LoginDTO;
import com.taskflow.api.dto.LoginResponseDTO;
import com.taskflow.api.dto.UsuarioCreateDTO;
import com.taskflow.api.dto.UsuarioDTO;
import com.taskflow.api.entidades.Usuario;
import com.taskflow.api.dao.RolDAO;
import com.taskflow.api.dao.UsuarioDAO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.security.crypto.password.PasswordEncoder;
import com.taskflow.api.seguridad.SecurityConfig;

@Service
@RequiredArgsConstructor
public class UsuarioService {
    
    private final UsuarioDAO usuarioDAO;
    private final RolDAO rolDAO;
    
    private final PasswordEncoder passwordEncoder;


    public UsuarioDTO crearUsuario(UsuarioCreateDTO createDTO) {
        // Validar que el email no exista
        if (usuarioDAO.existsByEmail(createDTO.getEmail())) {
            throw new RuntimeException("El email ya está registrado");
        }
        
        if (createDTO.getTelefono() != null && usuarioDAO.existsByTelefono(createDTO.getTelefono())) {
            throw new RuntimeException("El teléfono ya está registrado");
        }
        
        if (!rolDAO.existsById(createDTO.getRolId())) {
            throw new RuntimeException("El rol no existe");
        }
        
        Usuario usuario = new Usuario();
        usuario.setNombre(createDTO.getNombre());
        usuario.setApellidos(createDTO.getApellidos());
        usuario.setEmail(createDTO.getEmail());
        usuario.setTelefono(createDTO.getTelefono());
        usuario.setPassword(passwordEncoder.encode(createDTO.getPassword())); // ENCRIPTAR
        usuario.setRolId(createDTO.getRolId());
        
        Usuario guardado = usuarioDAO.save(usuario);
        return convertirADTO(guardado);
    }
    
    public List<UsuarioDTO> listarTodos() {
        return usuarioDAO.findAll().stream()
                .map(this::convertirADTO)
                .collect(Collectors.toList());
    }
    
    public List<UsuarioDTO> listarActivos() {
        return usuarioDAO.findByActivo(true).stream()
                .map(this::convertirADTO)
                .collect(Collectors.toList());
    }
    
    public List<UsuarioDTO> listarPorRol(Long rolId) {
        return usuarioDAO.findByRolId(rolId).stream()
                .map(this::convertirADTO)
                .collect(Collectors.toList());
    }
    
    public UsuarioDTO obtenerPorId(Long id) {
        Usuario usuario = usuarioDAO.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
        return convertirADTO(usuario);
    }
    
    public UsuarioDTO obtenerPorEmail(String email) {
        Usuario usuario = usuarioDAO.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
        return convertirADTO(usuario);
    }
    
    public UsuarioDTO actualizarUsuario(Long id, UsuarioDTO dto) {
        Usuario usuario = usuarioDAO.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
        
        // Validar email 
        if (!usuario.getEmail().equals(dto.getEmail()) && usuarioDAO.existsByEmail(dto.getEmail())) {
            throw new RuntimeException("El email ya está registrado");
        }
        
        //validar telefomo
        if (dto.getTelefono() != null && 
            !dto.getTelefono().equals(usuario.getTelefono()) && 
            usuarioDAO.existsByTelefono(dto.getTelefono())) {
            throw new RuntimeException("El teléfono ya está registrado");
        }
        
        if (!rolDAO.existsById(dto.getRolId())) { //rol existe
            throw new RuntimeException("El rol no existe");
        }
        
        usuario.setNombre(dto.getNombre());
        usuario.setApellidos(dto.getApellidos());
        usuario.setEmail(dto.getEmail());
        usuario.setTelefono(dto.getTelefono());
        usuario.setRolId(dto.getRolId());
        usuario.setActivo(dto.getActivo());
        
        Usuario actualizado = usuarioDAO.save(usuario);
        return convertirADTO(actualizado);
    }
    
    public void desactivarUsuario(Long id) {
        Usuario usuario = usuarioDAO.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
        usuario.setActivo(false);
        usuarioDAO.save(usuario);
    }
    
    public void eliminarUsuario(Long id) {
        usuarioDAO.deleteById(id);
    }
    
    private UsuarioDTO convertirADTO(Usuario usuario) {
        UsuarioDTO dto = new UsuarioDTO();
        dto.setId(usuario.getId());
        dto.setNombre(usuario.getNombre());
        dto.setApellidos(usuario.getApellidos());
        dto.setEmail(usuario.getEmail());
        dto.setTelefono(usuario.getTelefono());
        dto.setRolId(usuario.getRolId());
        dto.setFechaRegistro(usuario.getFechaRegistro());
        dto.setActivo(usuario.getActivo());
        
        rolDAO.findById(usuario.getRolId()).ifPresent(rol -> {
            dto.setRolNombre(rol.getNombre());
        });
        
        return dto;
    }

    public LoginResponseDTO login(LoginDTO loginDTO) {
        // Buscar usuario por email
        Usuario usuario = usuarioDAO.findByEmail(loginDTO.getEmail())
                .orElseThrow(() -> new RuntimeException("Email o contraseña incorrectos"));
        
        if (!usuario.getActivo()) { //si usuario esta activo
            throw new RuntimeException("Usuario desactivado");
        }
        
        // Validar contraseña
        if (!passwordEncoder.matches(loginDTO.getPassword(), usuario.getPassword())) {
            throw new RuntimeException("Email o contraseña incorrectos");
        }

        
        // respuesta
        LoginResponseDTO response = new LoginResponseDTO();
        response.setId(usuario.getId());
        response.setNombre(usuario.getNombre());
        response.setApellidos(usuario.getApellidos());
        response.setEmail(usuario.getEmail());
        response.setRolId(usuario.getRolId());
        response.setActivo(usuario.getActivo());
        
        // Obtener nombre de rol
        rolDAO.findById(usuario.getRolId()).ifPresent(rol -> {
            response.setRolNombre(rol.getNombre());
        });
        
        response.setMensaje("Login exitoso");
        
        return response;
    }
}