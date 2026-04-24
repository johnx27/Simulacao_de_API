package com.john.ApiUsuarios.Model;

public class UsuarioModel {
    private int id;
    private String name;
    private String cpf;
    private int idade;

    public UsuarioModel() {
        this.cpf = cpf;
        this.id = id;
        this.idade = idade;
        this.name = name;
    }

    public String getCpf() {
        return cpf;
    }

    public UsuarioModel setCpf(String cpf) {
        this.cpf = cpf;
        return this;
    }

    public int getId() {
        return id;
    }

    public UsuarioModel setId(int id) {
        this.id = id;
        return this;
    }

    public int getIdade() {
        return idade;
    }

    public UsuarioModel setIdade(int idade) {
        this.idade = idade;
        return this;
    }

    public String getName() {
        return name;
    }

    public UsuarioModel setName(String name) {
        this.name = name;
        return this;
    }

    @Override
    public String toString() {
        return
                "ID='" + id + '\'' +
                ", CPF=" + cpf +
                ", NAME='" + name + '\'' +
                ", IDADE=" + idade;
    }
}
