package ar.com.mycompany.servicesimp;

import ar.com.mycompany.dao.IVentasDAO;
import ar.com.mycompany.entities.Ventas;
import ar.com.mycompany.services.IVentasService;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VentasService implements IVentasService {

    @Autowired
    private IVentasDAO entityDao;
    public List<Ventas> getAll() {return entityDao.findAll(Sort.by(Sort.Direction.ASC,"fecha"));}




    public Ventas get(Integer id) {
        return entityDao.findById(id).orElse(null);
    }
    @Transactional
    public void save(Ventas entity) {
        entityDao.save(entity);
    }
    @Transactional
    public String delete(Ventas entity) {
        try {
            entityDao.delete(entity);
            return null;
        } catch (Exception e) {
            return e.getMessage().toString();
        }
    }
}