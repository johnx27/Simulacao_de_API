package com.john.ApiUsuarios.Repository;

import com.john.ApiUsuarios.Model.UsuarioModel;

import java.util.HashMap;
import java.util.Map;

public class Bancodedados {
    private HashMap<Integer,UsuarioModel> BD;
    private int score;

    public Bancodedados() {
        this.BD = new HashMap<>();
        this.score=0;
    }

    public void salvar(UsuarioModel model){
        model.setId(score++);
            BD.put(model.getId(), model);
        System.out.println("seu banco"+ BD);

    }

    public Map<Integer, UsuarioModel> Listar(){
        return BD;

    }

    public  Map<Integer, UsuarioModel> Delete(Integer id){
        BD.remove(id);
        return BD;
    }
}
