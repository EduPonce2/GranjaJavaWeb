package ar.com.mycompany.services;

import ar.com.mycompany.entities.Usuarios;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface IUsuariosService {
    List<Usuarios> getAll();
    Page<Usuarios> findAll(Pageable pageable);
    // Usamos el nombre que ya espera tu código histórico:
    List<Usuarios> findByDescrip(String filtro);
    Usuarios get(Integer id);
    void save(Usuarios entity);
    String delete(Usuarios entity);
}
