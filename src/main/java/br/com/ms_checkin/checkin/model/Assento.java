package br.com.ms_checkin.checkin.model;

import jakarta.persistence.*;

@Entity
public class Assento {
    @Id
    @GeneratedValue
    private Long id;

    private String number;

    private boolean occupied;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "checkIn_id", unique = true)
    private CheckIn checkIn;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNumber() {
        return number;
    }

    public void setNumber(String number) {
        this.number = number;
    }

    public boolean isOccupied() {
        return occupied;
    }

    public void setOccupied(boolean occupied) {
        this.occupied = occupied;
    }
}