package com.mycompany.exercicio14;

import javax.swing.JOptionPane;

public class Exercicio14 {

    public static void main(String[] args) {
        String texto1 = JOptionPane.showInputDialog("digite seu ano de nascimento");
        int ano1 = Integer.parseInt(texto1);
        String texto2 = JOptionPane.showInputDialog("digite o ano atual");
        int ano2 = Integer.parseInt(texto2);

        if (ano1 < ano2) {
            int idade = ano2 - ano1;
                    JOptionPane.showMessageDialog(null, "sua iadade é: " + idade);
        }else{
            JOptionPane.showMessageDialog(null, "ano de nascimento invalido");
        }

    }
}
