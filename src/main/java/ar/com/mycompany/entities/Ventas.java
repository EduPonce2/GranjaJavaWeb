package ar.com.mycompany.entities;

import jakarta.persistence.*;

import java.io.Serializable;
import java.time.LocalDate;

@Entity
@Table(name="ventas")
public class Ventas implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private LocalDate fecha;
    private Double cantidadVendida;
    private Double precio;

    @JoinColumn(name = "id_cultivo", referencedColumnName = "id", nullable = false)
    @ManyToOne
    private Cultivo cultivo;
    @JoinColumn (name = "id_compradores", referencedColumnName = "id", nullable = false)
    @ManyToOne
    private Compradores compradores;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Double getCantidadVendida() {
        return cantidadVendida;
    }

    public void setCantidadVendida(Double cantidadVendida) {
        this.cantidadVendida = cantidadVendida;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public Double getPrecio() {
        return precio;
    }

    public void setPrecio(Double precio) {
        this.precio = precio;
    }

    public Cultivo getCultivo() {
        return cultivo;
    }

    public void setCultivo(Cultivo cultivo) {
        this.cultivo = cultivo;
    }

    public Compradores getCompradores() {
        return compradores;
    }

    public void setCompradores(Compradores compradores) {
        this.compradores = compradores;
    }
}
