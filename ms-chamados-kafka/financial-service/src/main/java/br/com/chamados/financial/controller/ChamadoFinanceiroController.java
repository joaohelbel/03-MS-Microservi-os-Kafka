package br.com.chamados.financial.controller;

import br.com.chamados.financial.dto.AtualizarChamadoFinanceiroRequest;
import br.com.chamados.financial.model.ChamadoFinanceiro;
import br.com.chamados.financial.service.ChamadoFinanceiroService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/chamados/financeiro")
@RequiredArgsConstructor
public class ChamadoFinanceiroController {

    private final ChamadoFinanceiroService service;

    @PutMapping("/{id}")
    public ChamadoFinanceiro atualizar(@PathVariable Long id, @RequestBody AtualizarChamadoFinanceiroRequest req) {
        return service.atualizar(id, req);
    }

    @GetMapping("/{id}")
    public ChamadoFinanceiro consultar(@PathVariable Long id) {
        return service.buscar(id);
    }

    @GetMapping
    public List<ChamadoFinanceiro> listar() {
        return service.listar();
    }
}
