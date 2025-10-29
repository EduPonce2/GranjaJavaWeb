package ar.com.mycompany.dao;

import ar.com.mycompany.entities.Gastos;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IGastosDAO extends JpaRepository<Gastos, Integer> {

}
