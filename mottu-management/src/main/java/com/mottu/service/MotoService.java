package com.mottu.service;

import com.mottu.entity.Moto;
import com.mottu.repository.MotoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class MotoService {

    @Autowired
    private MotoRepository motoRepository;

    public List<Moto> findAll() {
        return motoRepository.findAll();
    }

    public Optional<Moto> findById(Long id) {
        return motoRepository.findById(id);
    }

    public Moto save(Moto moto) {
        return motoRepository.save(moto);
    }

    public void deleteById(Long id) {
        motoRepository.deleteById(id);
    }

    public List<Moto> findDisponiveis() {
        return motoRepository.findByStatus(Moto.StatusMoto.DISPONIVEL);
    }

    public List<Moto> findComBateriaBaixa() {
        return motoRepository.findComBateriaBaixa(30.0);
    }

    public boolean placaExists(String placa) {
        return motoRepository.existsByPlaca(placa);
    }
}
