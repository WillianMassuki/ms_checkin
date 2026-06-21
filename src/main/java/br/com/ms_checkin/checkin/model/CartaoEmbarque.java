package br.com.ms_checkin.checkin.model;

import jakarta.persistence.*;

@Entity
public class CartaoEmbarque {
    @Id
    @GeneratedValue
    private Long id;

    private String codigo;

    // Fetch LAZY para performance e JoinColumn com UNIQUE para garantir a restrição 1:1
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "checkin_id", unique = true)
    private CheckIn checkIn;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }
}
