package br.com.ms_checkin.checkin.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;

@Entity
public class CheckIn {
    @Id
    @GeneratedValue
    private Long id;

    /*
    @OneToOne
    private Reserva reserva;

    @OneToOne
    private Assento assento;

     */

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }
}