package ar.com.mycompany.dao;

import ar.com.mycompany.entities.Plantaciones;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface IPlantacionesDAO extends JpaRepository<Plantaciones, Long> {
@Query("select c from Plantaciones c where c.periodo = ?1")
List<Plantaciones> getlistPlantacionesPeriodo (String periodo);

@Query("select c from Plantaciones c where c.fecha between ?1 and ?2")
    List<Plantaciones> getPlantacionesByDateRange(LocalDate desde, LocalDate hasta);
}
