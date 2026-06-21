package br.com.ms_checkin.checkin.model;

import jakarta.persistence.*;

@Entity
public class Bagagem {

    @Id
    @GeneratedValue
    private Long id;

    private Double peso;

    // Ajuste no relacionamento: Lazy load e nomenclatura explícita da chave estrangeira
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "checkin_id")
    private CheckIn checkIn;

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
