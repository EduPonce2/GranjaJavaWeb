package ar.com.mycompany.dao;

import ar.com.mycompany.entities.Compradores;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository

public interface ICompradoresDAO extends JpaRepository<Compradores, Integer> {
    @Query("select c from Compradores c where c.nombre like?1")
    public List<Compradores> findByNombre(String nombre);
}
