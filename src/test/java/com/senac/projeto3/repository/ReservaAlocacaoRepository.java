package com.senac.projeto3.repository;

import com.senac.projeto3.entity.Reserva;
import com.senac.projeto3.entity.ReservaAlocacao;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ReservaAlocacaoRepository extends JpaRepository<ReservaAlocacao, Long> {
}
