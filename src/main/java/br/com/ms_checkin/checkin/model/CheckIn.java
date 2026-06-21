package br.com.ms_checkin.checkin.model;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
public class CheckIn {
    @Id
    @GeneratedValue
    private Long id;

    // Ajuste: Fetch LAZY e restrição unique para garantir o 1:1 no banco
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "reserva_id", unique = true)
    private Reserva reserva;

    // Ajuste: Fetch LAZY e restrição unique
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "assento_id", unique = true)
    private Assento assento;

    @OneToOne(mappedBy = "checkIn", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private CartaoEmbarque cartaoEmbarque;

    @OneToMany(mappedBy = "checkIn", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Bagagem> bagagens = new ArrayList<>();

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    // --- Métodos Auxiliares para Sincronização Bidirecional ---

    /*
    public void addBagagem(Bagagem bagagem) {
        bagagens.add(bagagem);
        bagagem.setCheckIn(this); // Sincroniza o outro lado
    }

    public void removeBagagem(Bagagem bagagem) {
        bagagens.remove(bagagem);
        bagagem.setCheckIn(null); // Desfaz o vínculo
    }

    public void adicionarCartao(CartaoEmbarque cartao) {
        this.cartaoEmbarque = cartao;
        cartao.setCheckIn(this);
    }

     */
}