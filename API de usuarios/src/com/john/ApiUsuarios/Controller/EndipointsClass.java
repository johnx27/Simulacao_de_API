package com.john.ApiUsuarios.Controller;


import com.john.ApiUsuarios.Dto.UsuarioDto;
import com.john.ApiUsuarios.Model.UsuarioModel;
import com.john.ApiUsuarios.Service.Cadastro;

import java.util.Map;
import java.util.Scanner;

public class EndipointsClass {
    Cadastro cad= new Cadastro();


    public Map <Integer, UsuarioModel> getDados(){
        return cad.Retornar();

    }

    public UsuarioModel postDados(UsuarioDto dto){
         return cad.cadastrarUser(dto);

    }

    public  Map<Integer, UsuarioModel> deleteDados(Integer ID){
        return cad.Delete(ID);

    }
}
