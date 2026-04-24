package com.john.ApiUsuarios.Service;

import com.john.ApiUsuarios.Dto.UsuarioDto;
import com.john.ApiUsuarios.Model.UsuarioModel;
import com.john.ApiUsuarios.Repository.Bancodedados;

import java.util.Map;

public class Cadastro {
    private  Bancodedados bd= new Bancodedados();

    public UsuarioModel cadastrarUser(UsuarioDto dto){
        UsuarioModel model= new UsuarioModel();
        if (dto.getName() == null){
            System.out.println("Nome vazio!");
        }else {
            System.out.println("Nome recebido+"+dto.getName());
            model.setName(dto.getName());
            model.setCpf(dto.getCpf());
            model.setIdade(dto.getIdade());

            bd.salvar(model);
        }
        return model;
    }

    public Map< Integer,UsuarioModel>  Retornar(){
        Map < Integer,UsuarioModel> banco= bd.Listar();
        return banco;
    }

    public  Map<Integer, UsuarioModel> Delete(Integer ID){
        Map<Integer, UsuarioModel> banco= bd.Delete(ID);
        return banco;
    }
}
