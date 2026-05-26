package com.fametro.agendamento.controller;

import com.fametro.agendamento.model.Consulta;
import com.fametro.agendamento.service.ConsultaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/consultas")
public class ConsultaController {

    @Autowired
    private ConsultaService service;

    @PostMapping
    public Consulta criarConsulta(@RequestBody Consulta consulta) {
        return service.criarConsulta(consulta);
    }

    @GetMapping
    public List<Consulta> listarConsultas() {
        return service.listarConsultas();
    }

    @GetMapping("/{id}")
    public Consulta buscarConsulta(@PathVariable Long id) {
        return service.buscarConsulta(id);
    }

    @DeleteMapping("/{id}")
    public String cancelarConsulta(@PathVariable Long id) {

        service.cancelarConsulta(id);

        return "Consulta cancelada com sucesso!";
    }
}