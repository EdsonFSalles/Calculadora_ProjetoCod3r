package br.com.cod3r.calc.visao;

import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Font;

import javax.swing.BorderFactory;
import javax.swing.JLabel;
import javax.swing.JPanel;

import br.com.cod3r.calc.Modelo.Memoria;
import br.com.cod3r.calc.Modelo.MemoriaObservador;

@SuppressWarnings("serial")
public class Display extends JPanel implements MemoriaObservador{
	
	private JLabel label;
	
	
	public Display() {
		Memoria.getInstancia().RegistrarObs(this);
		
		setBackground(new Color(46, 49, 50));
		label = new JLabel("0,00");
		label.setForeground(Color.WHITE);
		label.setFont(new Font("courier", Font.PLAIN, 30));
		setLayout(new FlowLayout(FlowLayout.RIGHT, 13, 25));
		setBorder( BorderFactory.createLineBorder(Color.BLACK));
		add(label);
	}
	
	@Override
	public void valorAlterado(String Evento) {
		label.setText(Evento);
		
	}
}
