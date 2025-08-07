package org.example;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Main {

    public static JButton criarBotao(JPanel panel, String textoBotao, ActionListener listener, MouseListener mouseListener) {
        JButton botao = new JButton(textoBotao);
        botao.addActionListener(listener);
        botao.addMouseListener(mouseListener);
        panel.add(botao);
        return botao;
    }

    public static JTextArea criarComentario(JPanel panel, String labelText) {
        JLabel comentarioLabel = new JLabel(labelText);
        JTextArea textArea = new JTextArea(5, 20);
        panel.add(comentarioLabel);
        panel.add(textArea);
        return textArea;
    }

    public static JTextField criarTexto(JPanel panel, String labelText) {
        JLabel label = new JLabel(labelText);
        JTextField textField = new JTextField(20);
        panel.add(label);
        panel.add(textField);
        return textField;
    }

    public static void opcoesAWS(JPanel panel) {
        JCheckBox interesseAWS = new JCheckBox("Tem interesse em AWS?");
        JRadioButton radioSim = new JRadioButton("Sim");
        JRadioButton radioNao = new JRadioButton("Não");
        ButtonGroup grupo = new ButtonGroup();
        grupo.add(radioSim);
        grupo.add(radioNao);
        panel.add(interesseAWS);
        panel.add(radioNao);
        panel.add(radioSim);
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Formulario de Contato");
        frame.setSize(400, 400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel panel = new JPanel();
        panel.setLayout(new FlowLayout());

        JTextField nomeField = criarTexto(panel, "Nome");

        JTextArea comentarioArea = criarComentario(panel, "Comentário");

        opcoesAWS(panel);

        ActionListener enviarListener = e -> {
            String nome = nomeField.getText();
            String comentario = comentarioArea.getText();
            System.out.println("Nome: " + nome + ", Comentário: " + comentario);
        };

        MouseListener enviarMouseListener = new MouseAdapter() {
            public void mouseEntered(MouseEvent e) {
                JButton botao = (JButton) e.getSource();
                botao.setText("Clique para Enviar");
            }
            public void mouseExited(MouseEvent e) {
                JButton botao = (JButton) e.getSource();
                botao.setText("Enviar");
            }
        };

       criarBotao(panel, "Enviar", enviarListener, enviarMouseListener);

        frame.add(panel);
        frame.setVisible(true);
    }
}