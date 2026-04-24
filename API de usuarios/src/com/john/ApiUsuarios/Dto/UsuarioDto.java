package com.john.ApiUsuarios.Dto;

public class UsuarioDto {
    private String name;
    private String cpf;
    private int idade;

    public String getCpf() {
        return cpf;
    }

    public int getIdade() {
        return idade;
    }

    public String getName() {
        return this.name;
    }

    public UsuarioDto setIdade(int idade) {
        this.idade = idade;
        return this;
    }

    public UsuarioDto setName(String name) {
        this.name = name;
        return this;
    }

    public UsuarioDto setCpf(String cpf) {
        this.cpf = cpf;
        return this;
    }
}
