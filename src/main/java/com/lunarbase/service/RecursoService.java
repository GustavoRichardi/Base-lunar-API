package com.lunarbase.service;

import com.lunarbase.exception.ResourceNotFoundException;
import com.lunarbase.model.Recurso;
import com.lunarbase.model.StatusRecurso;
import com.lunarbase.model.TipoRecurso;
import com.lunarbase.repository.RecursoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

@Service
@Transactional(readOnly = true)
public class RecursoService {

    private final RecursoRepository recursoRepository;

    public RecursoService(RecursoRepository recursoRepository) {
        this.recursoRepository = recursoRepository;
    }

    public List<Recurso> listarTodos() {
        return recursoRepository.findAll();
    }

    public Recurso buscarPorId(String id) {
        return recursoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Recurso", id));
    }

    public List<Recurso> listarPorTipo(TipoRecurso tipo) {
        return recursoRepository.findByTipo(tipo);
    }

    @Transactional
    public Recurso cadastrar(Recurso recurso) {
        // Campos gerados pelo backend (o app nao os envia)
        recurso.setId(UUID.randomUUID().toString());
        recurso.setDataLeitura(Instant.now().toString());
        recurso.setStatus(calcularStatus(recurso));
        return recursoRepository.save(recurso);
    }

    @Transactional
    public Recurso atualizar(String id, Recurso dados) {
        Recurso recurso = buscarPorId(id);
        recurso.setTipo(dados.getTipo());
        recurso.setNivelAtual(dados.getNivelAtual());
        recurso.setNivelCritico(dados.getNivelCritico());
        recurso.setLocalizacaoSensor(dados.getLocalizacaoSensor());
        recurso.setUnidadeMedida(dados.getUnidadeMedida());
        recurso.setCapacidadeReservatorioLitros(dados.getCapacidadeReservatorioLitros());
        recurso.setPercentualPotavel(dados.getPercentualPotavel());
        recurso.setTaxaReciclagemLitrosHora(dados.getTaxaReciclagemLitrosHora());
        recurso.setGeracaoSolarKw(dados.getGeracaoSolarKw());
        recurso.setConsumoAtualKw(dados.getConsumoAtualKw());
        recurso.setCapacidadeBateriaKwh(dados.getCapacidadeBateriaKwh());
        recurso.setEmModoReserva(dados.getEmModoReserva());
        recurso.setTemperaturaCelsius(dados.getTemperaturaCelsius());
        recurso.setNivelOxigenio(dados.getNivelOxigenio());
        recurso.setNivelCo2Ppm(dados.getNivelCo2Ppm());
        recurso.setPressaoInternaKpa(dados.getPressaoInternaKpa());
        recurso.setDataLeitura(Instant.now().toString());
        recurso.setStatus(calcularStatus(recurso));
        return recursoRepository.save(recurso);
    }

    @Transactional
    public void remover(String id) {
        Recurso recurso = buscarPorId(id);
        recursoRepository.delete(recurso);
    }

    /**
     * Calcula o status seguindo a mesma regra direcional usada no app:
     * - CLIMATIZACAO: quanto MAIOR o nivel, pior (acima do critico = CRITICO).
     * - AGUA / ENERGIA: quanto MENOR o nivel, pior (abaixo do critico = CRITICO).
     */
    private StatusRecurso calcularStatus(Recurso recurso) {
        if (recurso.getNivelAtual() == null || recurso.getNivelCritico() == null) {
            return StatusRecurso.OFFLINE;
        }

        double atual = recurso.getNivelAtual();
        double critico = recurso.getNivelCritico();

        if (recurso.getTipo() == TipoRecurso.CLIMATIZACAO) {
            if (atual > critico) {
                return StatusRecurso.CRITICO;
            }
            if (atual > critico - 3) {
                return StatusRecurso.ATENCAO;
            }
            return StatusRecurso.NORMAL;
        } else {
            if (atual < critico) {
                return StatusRecurso.CRITICO;
            }
            if (atual < critico + 10) {
                return StatusRecurso.ATENCAO;
            }
            return StatusRecurso.NORMAL;
        }
    }
}
