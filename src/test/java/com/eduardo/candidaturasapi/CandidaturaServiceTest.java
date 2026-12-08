package com.eduardo.candidaturasapi;

import com.eduardo.candidaturasapi.Exception.CandidaturaNaoEncontradaException;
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


//Liga o Mockito com o @ExtendWith
@ExtendWith(MockitoExtension.class)
public class CandidaturaServiceTest {

    // Cria o Repository de mentira, finge ser o banco
    @Mock
    private CandidaturaRepository candidaturaRepository;

    // Cria o Service de verdade e coloca o Repository de mentira dentro dele
    @InjectMocks
    private CandidaturaService candidaturaService;

    @Test
    void deveBuscarCandidaturaPorId() {

        Candidatura candidatura = new Candidatura();

        candidatura.setId(1L);
        candidatura.setEmpresa("Accenture");


        when(candidaturaRepository.findById(1L)).thenReturn(Optional.of(candidatura));

        var buscarCandidatura = candidaturaService.buscarPorId(1L);

        // Oq Eu espero
        assertEquals(candidatura, buscarCandidatura);
        assertEquals("Accenture", buscarCandidatura.getEmpresa());

    }

    @Test
    void buscarPorIdInexistenteTeste() {


        when(candidaturaRepository.findById(1L)).thenReturn(Optional.empty());


        assertThrows(CandidaturaNaoEncontradaException.class, () -> candidaturaService.buscarPorId(1L));
    }

    @Test
    void listarComValorNullTeste() {
        Candidatura candidatura = new Candidatura();


        candidatura.setEmpresa("Accenture");

        when(candidaturaRepository.findByEmpresa("Accenture")).thenReturn(List.of(candidatura));

        var resultado = candidaturaService.listar("Accenture");

        assertEquals(resultado, resultado.size());
    }
}
