package ar.com.mycompany.services;



import ar.com.mycompany.entities.Gastos;

import java.util.List;

public interface IGastosService {
    List<Gastos> getAll();

    Gastos get(Integer id);
    void save(Gastos entity);
    String delete(Gastos entity);
}