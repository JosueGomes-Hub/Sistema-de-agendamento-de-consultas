package com.fametro.agendamento.model;

public class Consulta {

    private Long id;
    private String paciente;
    private String data;
    private String especialidade;

    public Consulta() {
    }

    public Consulta(Long id, String paciente, String data, String especialidade) {
        this.id = id;
        this.paciente = paciente;
        this.data = data;
        this.especialidade = especialidade;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getPaciente() {
        return paciente;
    }

    public void setPaciente(String paciente) {
        this.paciente = paciente;
    }

    public String getData() {
        return data;
    }

    public void setData(String data) {
        this.data = data;
    }

    public String getEspecialidade() {
        return especialidade;
    }

    public void setEspecialidade(String especialidade) {
        this.especialidade = especialidade;
    }
}