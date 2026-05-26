package com.fametro.agendamento.service;

import com.fametro.agendamento.model.Consulta;
import com.fametro.agendamento.repository.ConsultaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ConsultaService {

    @Autowired
    private ConsultaRepository repository;

    public Consulta criarConsulta(Consulta consulta) {
        return repository.salvar(consulta);
    }

    public List<Consulta> listarConsultas() {
        return repository.listar();
    }

    public Consulta buscarConsulta(Long id) {
        return repository.buscarPorId(id);
    }

    public void cancelarConsulta(Long id) {
        repository.remover(id);
    }
}