package ar.com.mycompany.servicesimp;

import ar.com.mycompany.dao.ICultivoDAO;
import ar.com.mycompany.entities.Cultivo;
import ar.com.mycompany.services.ICultivoService;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CultivoService implements ICultivoService {

@Autowired
private ICultivoDAO entityDao;
    public List<Cultivo> getAll() {return entityDao.findAll(Sort.by(Sort.Direction.ASC,"descrip"));}


    public List<Cultivo> findByDescrip(String descrip) {
        return entityDao.findByDescrip("%"+descrip+"%");
    }

    public Cultivo get(Integer id) {
        return entityDao.findById(id).orElse(null);
    }
@Transactional
    public void save(Cultivo entity) {
        entityDao.save(entity);
    }
@Transactional
    public String delete(Cultivo entity) {
        try {
            entityDao.delete(entity);
            return null;
        } catch (Exception e) {
            return e.getMessage().toString();
        }
    }
}
