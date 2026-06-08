package br.com.ms_checkin.checkin.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;

@Entity
public class Bagagem {
    @Id
    @GeneratedValue
    private Long id;

    private Double peso;

    /*
    @ManyToOne
    private CheckIn checkIn;

     */

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Double getPeso() {
        return peso;
    }

    public void setPeso(Double peso) {
        this.peso = peso;
    }

}
