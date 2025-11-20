package com.taskflow.api.dao;

import com.taskflow.api.entidades.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface UsuarioDAO extends JpaRepository<Usuario, Long> {
    Optional<Usuario> findByEmail(String email);
    Optional<Usuario> findByTelefono(String telefono);
    List<Usuario> findByRolId(Long rolId); // busca por rolid (tipo long antes no era)
    List<Usuario> findByActivo(Boolean activo);
    boolean existsByEmail(String email);
    boolean existsByTelefono(String telefono);
}