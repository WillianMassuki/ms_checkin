package br.com.ms_checkin.checkin.repository;

import br.com.ms_checkin.checkin.model.Assento;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface AssentoRepository extends JpaRepository<Assento, Long> {
    Optional<Assento> findByNumber(String number);
}