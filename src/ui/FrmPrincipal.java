package ui;

import javax.swing.*;
import java.awt.*;

public class FrmPrincipal extends JFrame {

    public FrmPrincipal() {

        setTitle("Sistema de Funcionários - Prova A1");
        setSize(500, 300);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JLabel lblTitulo = new JLabel("Sistema de Funcionários", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 20));

        JButton btnCadastrar = new JButton("Cadastrar Funcionário");
        JButton btnConsultar = new JButton("Consultar Funcionários");

        btnCadastrar.addActionListener(e -> {
            new FrmCadastro().setVisible(true);
        });

        btnConsultar.addActionListener(e -> {
            new FrmConsulta().setVisible(true);
        });

        JPanel painel = new JPanel(new GridLayout(2, 1));

        painel.add(btnCadastrar);
        painel.add(btnConsultar);

        setLayout(new BorderLayout());

        add(lblTitulo, BorderLayout.NORTH);
        add(painel, BorderLayout.CENTER);
    }

    public static void main(String[] args) {
        new FrmPrincipal().setVisible(true);
    }
}