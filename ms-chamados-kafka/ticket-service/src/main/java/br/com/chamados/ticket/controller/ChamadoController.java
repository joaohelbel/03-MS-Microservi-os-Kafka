package br.com.chamados.ticket.controller;

import br.com.chamados.ticket.dto.ChamadoRequest;
import br.com.chamados.ticket.model.Chamado;
import br.com.chamados.ticket.model.ChamadoHistorico;
import br.com.chamados.ticket.service.ChamadoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/chamados")
@RequiredArgsConstructor
public class ChamadoController {

    private final ChamadoService service;

    @PostMapping
    public ResponseEntity<Chamado> abrir(@Valid @RequestBody ChamadoRequest req) {
        Chamado c = service.abrir(req);
        return ResponseEntity.created(URI.create("/api/chamados/" + c.getId())).body(c);
    }

    @GetMapping("/{id}")
    public Chamado consultar(@PathVariable Long id) {
        return service.buscar(id);
    }

    @GetMapping
    public List<Chamado> listar() {
        return service.listar();
    }

    @GetMapping("/{id}/historico")
    public List<ChamadoHistorico> historico(@PathVariable Long id) {
        return service.historico(id);
    }
}
