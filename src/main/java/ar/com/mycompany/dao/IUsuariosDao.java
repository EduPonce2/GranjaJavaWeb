package ar.com.mycompany.dao;

import ar.com.mycompany.entities.Usuarios;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface IUsuariosDao extends JpaRepository<Usuarios, Integer> {

    // Para login
    Optional<Usuarios> findByUsername(String username);

    // Para búsquedas desde la UI (coincide con findByDescrip del service)
    List<Usuarios> findByUsernameContainingIgnoreCase(String username);
}
