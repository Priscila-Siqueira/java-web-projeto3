package com.senac.projeto3.service;

import com.senac.projeto3.entity.Reserva;
import com.senac.projeto3.entity.Sala;
import com.senac.projeto3.repository.ReservaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ReservaService {

    private ReservaRepository reservaRepository;
    private SalaService salaService;

    public ReservaService(ReservaRepository reservaRepository, SalaService salaService) {
        this.reservaRepository = reservaRepository;
        this.salaService = salaService;
    }

    public Reserva criarReserva(Reserva novaReserva){
        Long idSala =  novaReserva.getSala().getId();
        Sala sala = this.salaService.buscarPorId(idSala);

        if (sala == null) {
            throw new IllegalStateException("Sala não encontrada");
        }

        novaReserva.setSala(sala);
        return this.reservaRepository.save(novaReserva);
    }

    public void deletarPorId(Long idReserva){
        this.reservaRepository.deleteById(idReserva);
    }

    public Reserva buscarPorId(Long idReserva){
        return this.reservaRepository.findById(idReserva).orElse(null);
    }

    public Reserva atualizarReserva(Long idReserva, Reserva atualizarReserva){
        Reserva reservaExistente = this.buscarPorId(idReserva);
        reservaExistente.setFim(atualizarReserva.getFim());
        reservaExistente.setInicio(atualizarReserva.getInicio());
        reservaExistente.setReservado_para(atualizarReserva.getReservado_para());

        Long idSala =  atualizarReserva.getSala().getId();
        Sala sala = this.salaService.buscarPorId(idSala);

        if (sala == null) {
            throw new IllegalStateException("Sala não encontrada");
        }

        reservaExistente.setSala(sala);

        return this.reservaRepository.save(reservaExistente);
    }

    public List<Reserva> listarReservas() {
        return this.reservaRepository.findAll();
    }

}
