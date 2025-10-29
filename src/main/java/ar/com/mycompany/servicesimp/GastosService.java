package ar.com.mycompany.servicesimp;

import ar.com.mycompany.dao.IGastosDAO;
import ar.com.mycompany.entities.Gastos;
import ar.com.mycompany.services.IGastosService;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GastosService implements IGastosService {

    @Autowired
    private IGastosDAO entityDao;
    public List<Gastos> getAll() {return entityDao.findAll(Sort.by(Sort.Direction.ASC,"precio"));}


    public Gastos get(Integer id) {
        return entityDao.findById(id).orElse(null);
    }
    @Transactional
    public void save(Gastos entity) {
        entityDao.save(entity);
    }
    @Transactional
    public String delete(Gastos entity) {
        try {
            entityDao.delete(entity);
            return null;
        } catch (Exception e) {
            return e.getMessage().toString();
        }
    }
}