package br.com.chamados.financial.service;

import br.com.chamados.financial.dto.AtualizarChamadoFinanceiroRequest;
import br.com.chamados.financial.model.ChamadoFinanceiro;
import br.com.chamados.financial.repository.ChamadoFinanceiroRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ChamadoFinanceiroService {

    private final ChamadoFinanceiroRepository repository;

    public ChamadoFinanceiro buscar(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Chamado financeiro não encontrado: " + id));
    }

    public List<ChamadoFinanceiro> listar() {
        return repository.findAll();
    }

    public ChamadoFinanceiro atualizar(Long id, AtualizarChamadoFinanceiroRequest req) {
        ChamadoFinanceiro c = buscar(id);
        c.setNumeroFatura(req.numeroFatura());
        c.setValorFatura(req.valorFatura());
        c.setDataVencimento(req.dataVencimento());
        c.setDataPagamento(req.dataPagamento());
        c.setFormaPagamento(req.formaPagamento());
        return repository.save(c);
    }
}
