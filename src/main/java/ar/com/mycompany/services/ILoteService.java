package ar.com.mycompany.services;

import ar.com.mycompany.entities.Lote;

import java.util.List;

public interface ILoteService {
    List<Lote> getAll();
    List<Lote> findByDescrip(String descrip);
    Lote get(Integer id);
    void save(Lote entity);
    String delete(Lote entity);
}
