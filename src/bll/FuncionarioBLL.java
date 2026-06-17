package bll;

import dal.FuncionarioDAL;
import dto.FuncionarioDTO;
import java.util.ArrayList;

public class FuncionarioBLL {

    public void cadastrar(FuncionarioDTO funcionario) {

        FuncionarioDAL dal = new FuncionarioDAL();

        dal.cadastrar(funcionario);
    }

    public ArrayList<FuncionarioDTO> listar() {

        FuncionarioDAL dal = new FuncionarioDAL();

        return dal.listar();
    }
}