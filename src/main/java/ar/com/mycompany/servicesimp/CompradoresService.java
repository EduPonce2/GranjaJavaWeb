package ar.com.mycompany.servicesimp;

import ar.com.mycompany.dao.ICompradoresDAO;
import ar.com.mycompany.entities.Compradores;
import ar.com.mycompany.services.ICompradoresService;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CompradoresService implements ICompradoresService {

    @Autowired
    private ICompradoresDAO entityDao;
    public List<Compradores> getAll() {return entityDao.findAll(Sort.by(Sort.Direction.ASC,"nombre"));}


    public List<Compradores> findByNombre (String nombre) {return entityDao.findByNombre("%"+nombre+"%");}

    public Compradores get(Integer id) {return entityDao.findById(id).orElse(null);}
    @Transactional
    public void save(Compradores entity) {
        entityDao.save(entity);
    }
    @Transactional
    public String delete(Compradores entity) {
        try {
            entityDao.delete(entity);
            return null;
        } catch (Exception e) {
            return e.getMessage().toString();
        }
    }
}