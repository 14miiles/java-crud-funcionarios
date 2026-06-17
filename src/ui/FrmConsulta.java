package ui;

import bll.FuncionarioBLL;
import dto.FuncionarioDTO;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;

public class FrmConsulta extends JFrame {

    private JTable tabela;
    private DefaultTableModel modelo;

    public FrmConsulta() {

        setTitle("Consulta de Funcionários");
        setSize(600, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        modelo = new DefaultTableModel();
        modelo.addColumn("ID");
        modelo.addColumn("Nome");
        modelo.addColumn("Cargo");
        modelo.addColumn("Salário");

        tabela = new JTable(modelo);

        JButton btnAtualizar = new JButton("Atualizar Lista");

        btnAtualizar.addActionListener(e -> carregarDados());

        add(new JScrollPane(tabela), BorderLayout.CENTER);
        add(btnAtualizar, BorderLayout.SOUTH);

        carregarDados();
    }

    private void carregarDados() {

        modelo.setRowCount(0);

        FuncionarioBLL bll = new FuncionarioBLL();

        ArrayList<FuncionarioDTO> lista = bll.listar();

        for (FuncionarioDTO f : lista) {

            modelo.addRow(new Object[]{
                    f.getId(),
                    f.getNome(),
                    f.getCargo(),
                    f.getSalario()
            });
        }
    }
}
