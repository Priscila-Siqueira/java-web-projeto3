package com.senac.projeto3.repository;

import com.senac.projeto3.entity.Reserva;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ReservaRepository extends JpaRepository <Reserva, Long> {
}
