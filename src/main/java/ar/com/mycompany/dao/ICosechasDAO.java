
package ar.com.mycompany.dao;

import ar.com.mycompany.entities.Cosechas;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository

public interface ICosechasDAO extends JpaRepository<Cosechas, Integer> {

}
