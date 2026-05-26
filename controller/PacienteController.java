package br.com.danilo.projetomedicina.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.danilo.projetomedicina.pacientes.DadosPacientes;

@RestController
@RequestMapping("/pacientes")	
public class PacienteController {
	
	@PostMapping
	public static void cadastrarClientes (@RequestBody DadosPacientes dadosPaciente) {
		System.out.println("Dados recebidos.. " + dadosPaciente);
	}
}
