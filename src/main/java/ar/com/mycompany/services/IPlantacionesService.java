package ar.com.mycompany.services;



import ar.com.mycompany.entities.Plantaciones;

import java.time.LocalDate;
import java.util.List;

public interface IPlantacionesService {
    List<Plantaciones> getAll();

    Plantaciones get(Long id);
    void save(Plantaciones entity);
    String delete(Plantaciones entity);
    List<Plantaciones> getlistPlantacionesPeriodo (String periodo); //lo que conecta la consulta de los periodos
    List <Plantaciones> getListPlantacionesByDateRange(LocalDate desde, LocalDate hasta); //consulta de fechas entre
}
