
package ar.com.mycompany.services;
import ar.com.mycompany.entities.Cosechas;

import java.util.List;

public interface ICosechasService {
    List<Cosechas> getAll();
    Cosechas get(Integer id);
    void save(Cosechas entity);
    String delete(Cosechas entity);
}
