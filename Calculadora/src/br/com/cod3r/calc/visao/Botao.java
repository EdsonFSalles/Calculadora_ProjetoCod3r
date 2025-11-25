package br.com.cod3r.calc.visao;

import java.awt.Color;
import java.awt.Font;

import javax.swing.BorderFactory;
import javax.swing.JButton;

@SuppressWarnings("serial")
public class Botao extends JButton {
	
	
	public Botao(String Texto, Color Color) {
		setText(Texto);
		setFont(new Font("courier", Font.PLAIN, 30));
		setOpaque(true);
		setBackground(Color);
		setForeground(Color.WHITE);
		setBorder(BorderFactory.createLineBorder(Color.BLACK));
	}
}
