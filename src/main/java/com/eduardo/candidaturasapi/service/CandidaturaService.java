package com.eduardo.candidaturasapi.service;

import com.eduardo.candidaturasapi.dto.AtualizarStatusRequest;
import com.eduardo.candidaturasapi.model.Candidatura;
import com.eduardo.candidaturasapi.repository.CandidaturaRepository;
import com.eduardo.candidaturasapi.dto.CandidaturaRequest;
import com.eduardo.candidaturasapi.exception.CandidaturaNaoEncontradaException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CandidaturaService {

    // Injeção de dependencia
    private final CandidaturaRepository candidaturaRepository;

    public CandidaturaService(CandidaturaRepository candidaturaRepository) {
        this.candidaturaRepository = candidaturaRepository;
    }

    // Metodo Salvar
    public Candidatura salvar(CandidaturaRequest request) {

        Candidatura candidatura = new Candidatura();

        candidatura.setEmpresa(request.empresa());
        candidatura.setCargo(request.cargo());
        candidatura.setStatus(request.status());
        candidatura.setDataCandidatura(request.dataCandidatura());
        candidatura.setLinkVaga(request.linkVaga());

        return candidaturaRepository.save(candidatura);
    }

    // Metodo Listar
    public List<Candidatura> listar(String empresa) {

        if (empresa == null) {
            return candidaturaRepository.findAll();
        }
        return candidaturaRepository.findByEmpresa(empresa);
    }

    // Busca por ID
    public Candidatura buscarPorId(Long id) {

        var buscarCandidatura = candidaturaRepository.findById(id);

        if (buscarCandidatura.isEmpty()) {
            throw new CandidaturaNaoEncontradaException();
        }
        return buscarCandidatura.get();
    }

    // Metodo Atualizar
    public Candidatura atualizar(Long id, CandidaturaRequest request) {

        Candidatura candidatura = buscarPorId(id);

        candidatura.setEmpresa(request.empresa());
        candidatura.setCargo(request.cargo());
        candidatura.setStatus(request.status());
        candidatura.setDataCandidatura(request.dataCandidatura());
        candidatura.setLinkVaga(request.linkVaga());

        return candidaturaRepository.save(candidatura);
    }

    // Metodo Deletar
    public void deletar(Long id) {

        Candidatura procurarCandidatura = buscarPorId(id);

        candidaturaRepository.delete(procurarCandidatura);
    }

    // Metodo AtualizarStatus
    public Candidatura atualizarStatus(Long id, AtualizarStatusRequest request) {

        Candidatura candidatura = buscarPorId(id);

        candidatura.setStatus(request.statusCandidatura());

        return candidaturaRepository.save(candidatura);
    }
}
