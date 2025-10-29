package ar.com.mycompany.servicesimp;

import ar.com.mycompany.dao.ILoteDAO;
import ar.com.mycompany.entities.Lote;
import ar.com.mycompany.services.ILoteService;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LoteService implements ILoteService {

    @Autowired
    private ILoteDAO entityDao;
    public List<Lote> getAll() {return entityDao.findAll(Sort.by(Sort.Direction.ASC,"descrip"));}


    public List<Lote> findByDescrip(String descrip) {
        return entityDao.findByDescrip("%"+descrip+"%");
    }

    public Lote get(Integer id) {
        return entityDao.findById(id).orElse(null);
    }
    @Transactional
    public void save(Lote entity) {
        entityDao.save(entity);
    }
    @Transactional
    public String delete(Lote entity) {
        try {
            entityDao.delete(entity);
            return null;
        } catch (Exception e) {
            return e.getMessage().toString();
        }
    }
}
