import com.john.ApiUsuarios.Controller.EndipointsClass;
import com.john.ApiUsuarios.Dto.UsuarioDto;
import com.john.ApiUsuarios.Model.UsuarioModel;
import com.john.ApiUsuarios.Service.Cadastro;

import javax.swing.text.html.Option;
import java.util.Map;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner scnn= new Scanner(System.in);
        EndipointsClass dde= new EndipointsClass();
        UsuarioDto dto= new UsuarioDto();
        String user;

      do{
          System.out.println("digite seu nome");
          dto.setName(scnn.nextLine());
          System.out.println("sua idade:");
          dto.setIdade(scnn.nextInt());
          scnn.nextLine();
          System.out.println("seu cpf:");
          dto.setCpf(scnn.nextLine());

          UsuarioModel model= dde.postDados(dto);

          System.out.println("usuario criado="+ model.getName());
          System.out.println("clique x para sair e V continuar:");
          user= scnn.nextLine();

      }while (!user.equals("x"));


        Map< Integer,UsuarioModel> map= dde.getDados();
        System.out.println(" sua lista"+map);
        System.out.println("digite o id do produto que deseja:");
        int option= scnn.nextInt();
        System.out.println(map.get(option));

        System.out.println("qual deseja deletar:");
        int options= scnn.nextInt();
        if (map.containsKey(options)){
            dde.deleteDados(options);
            System.out.println("sucess");
        }
        System.out.println(map);




    }
}