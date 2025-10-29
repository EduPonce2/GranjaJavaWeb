package ar.com.mycompany.dao;

import ar.com.mycompany.entities.Lote;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository

public interface ILoteDAO extends JpaRepository<Lote, Integer> {
    @Query("select c from Lote c where c.descrip like?1")
    List<Lote> findByDescrip(String descrip);
}