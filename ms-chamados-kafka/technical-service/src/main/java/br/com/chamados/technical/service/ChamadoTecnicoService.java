package br.com.chamados.technical.service;

import br.com.chamados.technical.dto.AtualizarChamadoTecnicoRequest;
import br.com.chamados.technical.model.ChamadoTecnico;
import br.com.chamados.technical.repository.ChamadoTecnicoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ChamadoTecnicoService {

    private final ChamadoTecnicoRepository repository;

    public ChamadoTecnico buscar(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Chamado técnico não encontrado: " + id));
    }

    public List<ChamadoTecnico> listar() {
        return repository.findAll();
    }

    public ChamadoTecnico atualizar(Long id, AtualizarChamadoTecnicoRequest req) {
        ChamadoTecnico c = buscar(id);
        c.setTipoConexao(req.tipoConexao());
        c.setVelocidadeContratada(req.velocidadeContratada());
        c.setVelocidadeInformada(req.velocidadeInformada());
        c.setPossuiSinal(req.possuiSinal());
        c.setEnderecoInstalacao(req.enderecoInstalacao());
        c.setNecessitaVisita(req.necessitaVisita());
        return repository.save(c);
    }
}
