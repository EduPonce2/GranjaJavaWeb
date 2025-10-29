package ar.com.mycompany.services;

import ar.com.mycompany.entities.Cultivo;

import java.util.List;

public interface ICultivoService {
    List<Cultivo> getAll();
    List<Cultivo> findByDescrip(String descrip);
    Cultivo get(Integer id);
    void save(Cultivo entity);
    String delete(Cultivo entity);
}
