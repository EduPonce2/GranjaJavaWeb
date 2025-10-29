package ar.com.mycompany.dao;

import ar.com.mycompany.entities.Cultivo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository

public interface ICultivoDAO extends JpaRepository<Cultivo, Integer> {
    @Query("select c from Cultivo c where c.descrip like?1")
    public List<Cultivo> findByDescrip(String descrip);
}
