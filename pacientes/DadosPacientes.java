package br.com.danilo.projetomedicina.pacientes;

import br.com.danilo.projetomedicina.endereco.DadosEnderecoPacientes;

public record DadosPacientes(String nome, String cpf, String telefone, String email, DadosEnderecoPacientes enderecoPaciente) {
}
