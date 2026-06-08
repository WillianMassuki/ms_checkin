package br.com.ms_checkin.checkin.repository;

import br.com.ms_checkin.checkin.model.Bagagem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BagagemRepository extends JpaRepository<Bagagem, Long> {
}

