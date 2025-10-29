package ar.com.mycompany.servicesimp;

import ar.com.mycompany.dao.IPlantacionesDAO;
import ar.com.mycompany.entities.Plantaciones;
import ar.com.mycompany.services.IPlantacionesService;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class PlantacionesService implements IPlantacionesService {

    @Autowired
    private IPlantacionesDAO entityDao;
    public List<Plantaciones> getAll() {
        return entityDao.findAll(Sort.by(Sort.Direction.ASC, "fecha"));
    }



    public Plantaciones get(Long id) {
        return entityDao.findById(id).orElse(null);
    }
    @Transactional
    public void save(Plantaciones entity) {
        entityDao.save(entity);
    }
    @Transactional
    public String delete(Plantaciones entity) {
        try {
            entityDao.delete(entity);
            return null;
        } catch (Exception e) {
            return e.getMessage().toString();
        }
    }

    public List<Plantaciones> getlistPlantacionesPeriodo(String periodo) {
        return entityDao.getlistPlantacionesPeriodo(periodo);
    }

    public List<Plantaciones> getListPlantacionesByDateRange(LocalDate desde, LocalDate hasta) {
        return entityDao.getPlantacionesByDateRange(desde, hasta);
    }


}

