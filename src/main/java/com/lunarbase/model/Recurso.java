package com.lunarbase.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

/**
 * Modelo unificado de Recurso consumido pelo aplicativo mobile.
 * Cobre os 3 tipos exigidos pela GS mobile: AGUA, ENERGIA e CLIMATIZACAO.
 * Os campos especificos de cada tipo ficam nulos quando nao se aplicam.
 */
@Entity
@Table(name = "recursos")
public class Recurso {

    @Id
    private String id;

    @Enumerated(EnumType.STRING)
    private TipoRecurso tipo;

    @Enumerated(EnumType.STRING)
    private StatusRecurso status;

    private Double nivelAtual;
    private Double nivelCritico;
    private String dataLeitura;
    private String localizacaoSensor;
    private String unidadeMedida;

    // Campos especificos de AGUA
    private Double capacidadeReservatorioLitros;
    private Double percentualPotavel;
    private Double taxaReciclagemLitrosHora;

    // Campos especificos de ENERGIA
    private Double geracaoSolarKw;
    private Double consumoAtualKw;
    private Double capacidadeBateriaKwh;
    private Boolean emModoReserva;

    // Campos especificos de CLIMATIZACAO
    private Double temperaturaCelsius;
    private Double nivelOxigenio;
    private Double nivelCo2Ppm;
    private Double pressaoInternaKpa;

    public Recurso() {
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public TipoRecurso getTipo() {
        return tipo;
    }

    public void setTipo(TipoRecurso tipo) {
        this.tipo = tipo;
    }

    public StatusRecurso getStatus() {
        return status;
    }

    public void setStatus(StatusRecurso status) {
        this.status = status;
    }

    public Double getNivelAtual() {
        return nivelAtual;
    }

    public void setNivelAtual(Double nivelAtual) {
        this.nivelAtual = nivelAtual;
    }

    public Double getNivelCritico() {
        return nivelCritico;
    }

    public void setNivelCritico(Double nivelCritico) {
        this.nivelCritico = nivelCritico;
    }

    public String getDataLeitura() {
        return dataLeitura;
    }

    public void setDataLeitura(String dataLeitura) {
        this.dataLeitura = dataLeitura;
    }

    public String getLocalizacaoSensor() {
        return localizacaoSensor;
    }

    public void setLocalizacaoSensor(String localizacaoSensor) {
        this.localizacaoSensor = localizacaoSensor;
    }

    public String getUnidadeMedida() {
        return unidadeMedida;
    }

    public void setUnidadeMedida(String unidadeMedida) {
        this.unidadeMedida = unidadeMedida;
    }

    public Double getCapacidadeReservatorioLitros() {
        return capacidadeReservatorioLitros;
    }

    public void setCapacidadeReservatorioLitros(Double capacidadeReservatorioLitros) {
        this.capacidadeReservatorioLitros = capacidadeReservatorioLitros;
    }

    public Double getPercentualPotavel() {
        return percentualPotavel;
    }

    public void setPercentualPotavel(Double percentualPotavel) {
        this.percentualPotavel = percentualPotavel;
    }

    public Double getTaxaReciclagemLitrosHora() {
        return taxaReciclagemLitrosHora;
    }

    public void setTaxaReciclagemLitrosHora(Double taxaReciclagemLitrosHora) {
        this.taxaReciclagemLitrosHora = taxaReciclagemLitrosHora;
    }

    public Double getGeracaoSolarKw() {
        return geracaoSolarKw;
    }

    public void setGeracaoSolarKw(Double geracaoSolarKw) {
        this.geracaoSolarKw = geracaoSolarKw;
    }

    public Double getConsumoAtualKw() {
        return consumoAtualKw;
    }

    public void setConsumoAtualKw(Double consumoAtualKw) {
        this.consumoAtualKw = consumoAtualKw;
    }

    public Double getCapacidadeBateriaKwh() {
        return capacidadeBateriaKwh;
    }

    public void setCapacidadeBateriaKwh(Double capacidadeBateriaKwh) {
        this.capacidadeBateriaKwh = capacidadeBateriaKwh;
    }

    public Boolean getEmModoReserva() {
        return emModoReserva;
    }

    public void setEmModoReserva(Boolean emModoReserva) {
        this.emModoReserva = emModoReserva;
    }

    public Double getTemperaturaCelsius() {
        return temperaturaCelsius;
    }

    public void setTemperaturaCelsius(Double temperaturaCelsius) {
        this.temperaturaCelsius = temperaturaCelsius;
    }

    public Double getNivelOxigenio() {
        return nivelOxigenio;
    }

    public void setNivelOxigenio(Double nivelOxigenio) {
        this.nivelOxigenio = nivelOxigenio;
    }

    public Double getNivelCo2Ppm() {
        return nivelCo2Ppm;
    }

    public void setNivelCo2Ppm(Double nivelCo2Ppm) {
        this.nivelCo2Ppm = nivelCo2Ppm;
    }

    public Double getPressaoInternaKpa() {
        return pressaoInternaKpa;
    }

    public void setPressaoInternaKpa(Double pressaoInternaKpa) {
        this.pressaoInternaKpa = pressaoInternaKpa;
    }
}
