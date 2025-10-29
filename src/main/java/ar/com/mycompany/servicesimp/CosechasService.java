

package ar.com.mycompany.servicesimp;

import ar.com.mycompany.dao.ICosechasDAO;
import ar.com.mycompany.entities.Cosechas;
import ar.com.mycompany.services.ICosechasService;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CosechasService implements ICosechasService {

    @Autowired
    private ICosechasDAO entityDao;
    public List<Cosechas> getAll() {return entityDao.findAll(Sort.by(Sort.Direction.ASC,"fecha"));}


    public Cosechas get(Integer id) {
        return entityDao.findById(id).orElse(null);
    }
    @Transactional
    public void save(Cosechas entity) {
        entityDao.save(entity);
    }
    @Transactional
    public String delete(Cosechas entity) {
        try {
            entityDao.delete(entity);
            return null;
        } catch (Exception e) {
            return e.getMessage().toString();
        }
    }
}

