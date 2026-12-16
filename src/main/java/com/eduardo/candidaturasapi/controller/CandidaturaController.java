package com.eduardo.candidaturasapi.controller;

import com.eduardo.candidaturasapi.dto.AtualizarStatusRequest;
import com.eduardo.candidaturasapi.model.Candidatura;
import com.eduardo.candidaturasapi.dto.CandidaturaRequest;
import com.eduardo.candidaturasapi.service.CandidaturaService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/candidaturas")
public class CandidaturaController {

    private final CandidaturaService candidaturaService;

    public CandidaturaController(CandidaturaService candidaturaService) {
        this.candidaturaService = candidaturaService;
    }

    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping
    public Candidatura cadastrar(@RequestBody @Valid CandidaturaRequest request) {
        return candidaturaService.salvar(request);
    }

    @GetMapping
    public List<Candidatura> listar(@RequestParam(required = false) String empresa) {
        return candidaturaService.listar(empresa);
    }

    @ResponseStatus(HttpStatus.OK)
    @GetMapping("/{id}")
    public Candidatura buscarPorId(@PathVariable Long id) {
        return candidaturaService.buscarPorId(id);
    }

    @PutMapping("/{id}")
    public Candidatura atualizar(@PathVariable Long id, @RequestBody @Valid CandidaturaRequest request) {
        return candidaturaService.atualizar(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deletar(@PathVariable Long id) {
        candidaturaService.deletar(id);
    }

    @PatchMapping("/{id}")
    public Candidatura atualizarStatus(@PathVariable Long id, @RequestBody @Valid AtualizarStatusRequest atualizarStatusRequest) {
        return candidaturaService.atualizarStatus(id, atualizarStatusRequest);
    }
}
