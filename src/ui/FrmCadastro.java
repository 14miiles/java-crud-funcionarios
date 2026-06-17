package ui;

import bll.FuncionarioBLL;
import dto.FuncionarioDTO;

import javax.swing.*;
import java.awt.*;

public class FrmCadastro extends JFrame {

    public FrmCadastro() {

        setTitle("Cadastro de Funcionário");
        setSize(400, 250);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        setLayout(new GridLayout(4, 2));

        JLabel lblNome = new JLabel("Nome:");
        JTextField txtNome = new JTextField();

        JLabel lblCargo = new JLabel("Cargo:");
        JTextField txtCargo = new JTextField();

        JLabel lblSalario = new JLabel("Salário:");
        JTextField txtSalario = new JTextField();

        JButton btnSalvar = new JButton("Salvar");

        btnSalvar.addActionListener(e -> {

            try {

                FuncionarioDTO funcionario = new FuncionarioDTO();

                funcionario.setNome(txtNome.getText());
                funcionario.setCargo(txtCargo.getText());
                funcionario.setSalario(
                        Double.parseDouble(txtSalario.getText())
                );

                FuncionarioBLL bll = new FuncionarioBLL();
                bll.cadastrar(funcionario);

                JOptionPane.showMessageDialog(
                        this,
                        "Funcionário cadastrado com sucesso!"
                );

                txtNome.setText("");
                txtCargo.setText("");
                txtSalario.setText("");

            } catch (NumberFormatException ex) {

                JOptionPane.showMessageDialog(
                        this,
                        "Digite um salário válido!"
                );
            }
        });

        add(lblNome);
        add(txtNome);

        add(lblCargo);
        add(txtCargo);

        add(lblSalario);
        add(txtSalario);

        add(new JLabel(""));
        add(btnSalvar);
    }
}