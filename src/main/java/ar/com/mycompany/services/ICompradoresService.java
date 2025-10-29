package ar.com.mycompany.services;

import ar.com.mycompany.entities.Compradores;

import java.util.List;

public interface ICompradoresService {
    List<Compradores> getAll();
    List<Compradores> findByNombre(String nombre);
    Compradores get(Integer id);
    void save(Compradores entity);
    String delete(Compradores entity);
}