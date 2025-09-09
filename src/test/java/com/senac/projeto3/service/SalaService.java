package com.senac.projeto3.service;

import com.senac.projeto3.entity.Sala;
import com.senac.projeto3.repository.SalaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SalaService {

    //@Autowired = mesma função do construtor, menos trabalhoso na criação
    // MAS é a mais propício de dar erro
    @Autowired
    private SalaRepository salaRepository;

    public Sala criarSala(Sala novaSala){
        return this.salaRepository.save(novaSala);
    }

    public void deletarPorId(Long idSala){
        this.salaRepository.deleteById(idSala);
    }

    public Sala buscarPorId(Long idSala){
       return this.salaRepository.findById(idSala).orElse(null);
    }

    public Sala atualizarSala(Long idSala, Sala atualizarSala){
        Sala salaExistente = this.buscarPorId(idSala);
        salaExistente.setBloco(atualizarSala.getBloco());
        salaExistente.setCapacidade(atualizarSala.getCapacidade());
        salaExistente.setNome(atualizarSala.getNome());
        return this.salaRepository.save(salaExistente);
    }

    public List<Sala> listarSalas(){
        return this.salaRepository.findAll();
    }

}
