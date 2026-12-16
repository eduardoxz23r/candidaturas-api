package com.eduardo.candidaturasapi;

import com.eduardo.candidaturasapi.exception.CandidaturaNaoEncontradaException;
import com.eduardo.candidaturasapi.model.Candidatura;
import com.eduardo.candidaturasapi.repository.CandidaturaRepository;
import com.eduardo.candidaturasapi.service.CandidaturaService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class CandidaturaServiceTest {

    @Mock
    private CandidaturaRepository candidaturaRepository;

    @InjectMocks
    private CandidaturaService candidaturaService;

    @Test
    void deveBuscarCandidaturaPorId() {
        Candidatura candidatura = new Candidatura();
        candidatura.setId(1L);
        candidatura.setEmpresa("Accenture");

        when(candidaturaRepository.findById(1L)).thenReturn(Optional.of(candidatura));

        var resultado = candidaturaService.buscarPorId(1L);

        assertEquals(candidatura, resultado);
        assertEquals("Accenture", resultado.getEmpresa());
    }

    @Test
    void deveLancarExcecaoQuandoIdNaoExiste() {
        when(candidaturaRepository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(CandidaturaNaoEncontradaException.class,
                () -> candidaturaService.buscarPorId(1L));
    }

    @Test
    void deveListarCandidaturasDaEmpresa() {
        Candidatura candidatura = new Candidatura();
        candidatura.setEmpresa("Accenture");

        when(candidaturaRepository.findByEmpresa("Accenture")).thenReturn(List.of(candidatura));

        var resultado = candidaturaService.listar("Accenture");

        assertEquals(1, resultado.size());
    }

    @Test
    void deveListarTodasQuandoEmpresaForNula() {
        Candidatura candidatura = new Candidatura();
        candidatura.setEmpresa("Accenture");

        when(candidaturaRepository.findAll()).thenReturn(List.of(candidatura));

        var resultado = candidaturaService.listar(null);

        assertEquals(1, resultado.size());
    }
}