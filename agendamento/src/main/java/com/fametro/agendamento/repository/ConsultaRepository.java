package com.fametro.agendamento.repository;

import com.fametro.agendamento.model.Consulta;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class ConsultaRepository {

    private final List<Consulta> consultas = new ArrayList<>();

    public Consulta salvar(Consulta consulta) {
        consultas.add(consulta);
        return consulta;
    }

    public List<Consulta> listar() {
        return consultas;
    }

    public Consulta buscarPorId(Long id) {

        for (Consulta consulta : consultas) {

            if (consulta.getId().equals(id)) {
                return consulta;
            }
        }

        return null;
    }

    public void remover(Long id) {
        consultas.removeIf(
            consulta -> consulta.getId().equals(id)
        );
    }
}