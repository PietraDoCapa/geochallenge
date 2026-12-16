
package com.geochallenge.geochallenge.service;

import com.geochallenge.geochallenge.Entity.Pais;
import com.geochallenge.geochallenge.repository.PaisRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PaisService {

    private final PaisRepository paisRepository;

    public PaisService(PaisRepository paisRepository) {
        this.paisRepository = paisRepository;
    }

    public Pais cadastrarPais(Pais pais) {
        return paisRepository.save(pais);
    }

    public List<Pais> cadastrarVarios(List<Pais> paises) {
        return paisRepository.saveAll(paises);
    }

    public List<Pais> listarPaises() {
        return paisRepository.findAll();
    }

    public List<Pais> buscarPaisesAleatorios(int quantidade) {
        return paisRepository.buscarPaisesAleatorios(quantidade);
    }

    public Pais buscarPaisPorId(Long id) {
        return paisRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("País não encontrado."));
    }

    public void excluirPais(Long id) {
        Pais pais = buscarPaisPorId(id);
        paisRepository.delete(pais);
    }
}
