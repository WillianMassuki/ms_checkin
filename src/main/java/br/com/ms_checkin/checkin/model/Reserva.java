package br.com.ms_checkin.checkin.model;

import jakarta.persistence.*;

@Entity
public class Reserva {
    @Id
    @GeneratedValue
    private Long id;

    private Long passengerId;
    private Long flightId;

    private boolean checkedIn;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "checkIn_id", unique = true)
    private CheckIn checkIn;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getPassengerId() {
        return passengerId;
    }

    public void setPassengerId(Long passengerId) {
        this.passengerId = passengerId;
    }

    public Long getFlightId() {
        return flightId;
    }

    public void setFlightId(Long flightId) {
        this.flightId = flightId;
    }

    public boolean isCheckedIn() {
        return checkedIn;
    }

    public void setCheckedIn(boolean checkedIn) {
        this.checkedIn = checkedIn;
    }
}