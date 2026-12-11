package br.com.chamados.technical.controller;

import br.com.chamados.technical.dto.AtualizarChamadoTecnicoRequest;
import br.com.chamados.technical.model.ChamadoTecnico;
import br.com.chamados.technical.service.ChamadoTecnicoService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/chamados/tecnico")
@RequiredArgsConstructor
public class ChamadoTecnicoController {

    private final ChamadoTecnicoService service;

    @PutMapping("/{id}")
    public ChamadoTecnico atualizar(@PathVariable Long id, @RequestBody AtualizarChamadoTecnicoRequest req) {
        return service.atualizar(id, req);
    }

    @GetMapping("/{id}")
    public ChamadoTecnico consultar(@PathVariable Long id) {
        return service.buscar(id);
    }

    @GetMapping
    public List<ChamadoTecnico> listar() {
        return service.listar();
    }
}
