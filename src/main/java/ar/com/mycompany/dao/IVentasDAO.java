package ar.com.mycompany.dao;

import ar.com.mycompany.entities.Ventas;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IVentasDAO extends JpaRepository<Ventas, Integer> {

}