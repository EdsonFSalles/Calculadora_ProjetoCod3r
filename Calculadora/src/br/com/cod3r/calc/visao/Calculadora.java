package br.com.cod3r.calc.visao;

import java.awt.BorderLayout;
import java.awt.Dimension;

import javax.swing.JFrame;

@SuppressWarnings("serial")
public class Calculadora extends JFrame {
	
	public Calculadora() {
		
		 organizarLayout();
		 
		 setSize(330, 380);
		 setDefaultCloseOperation(EXIT_ON_CLOSE);
		 setLocationRelativeTo(null);
		 setVisible(true);
		 setResizable(false);
	}
	
	private void organizarLayout() {
		setLayout(new BorderLayout());
		
		Display display = new Display();
		display.setPreferredSize(new Dimension(232, 70));
		add(display, BorderLayout.NORTH);
		
		Teclado teclado = new Teclado();
		add(teclado);
		
	}

	public static void main(String[] args) {
		new Calculadora();
		
	}
	
	
}
