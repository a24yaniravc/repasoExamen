package com.modelo;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(name="DetallePedido")
public class DetallePedido {
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private int id;
    private String direccionEnvio;
    private String estado;

    @OneToOne(cascade = CascadeType.ALL)
    Pedido pedido;

    /**
     * Constructor para hybernate
     */
    public DetallePedido(){

    }

    /**
     * Constructor para hybernate
     * @param direccionEnvio
     * @param estado
     */
    public DetallePedido(String direccionEnvio, String estado) {
        this.direccionEnvio = direccionEnvio;
        this.estado = estado;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getDireccionEnvio() {
        return direccionEnvio;
    }

    public void setDireccionEnvio(String direccionEnvio) {
        this.direccionEnvio = direccionEnvio;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public Pedido getPedido() {
        return pedido;
    }

    public void setPedido(Pedido pedido) {
        this.pedido = pedido;
    }

    @Override
    public String toString() {
        return "DetallePedido [id=" + id + ", direccionEnvio=" + direccionEnvio + ", estado=" + estado + "]";
    }
}
