package br.com.cod3r.calc.visao;

import java.awt.Color;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JPanel;

import br.com.cod3r.calc.Modelo.Memoria;

@SuppressWarnings("serial")
public class Teclado extends JPanel  implements ActionListener{
	
	private final Color PADRAO_CINZA_ESCURO = new Color(68, 68, 68);
	private final Color PADRAO_CINZA_CLARO = new Color(99, 99, 99);
	private final Color PADRAO_LARANJA = new Color(242, 163, 60);
	
	public Teclado() {
		
		GridBagLayout layout = new GridBagLayout();
		
		GridBagConstraints c = new GridBagConstraints();
		
		setLayout(layout);
		c.fill = GridBagConstraints.BOTH;
		c.weightx = 1;
		c.weighty = 1;
		setBorder( BorderFactory.createLineBorder(Color.BLACK));
		
		c.gridwidth = 2;
		adicionarBotao("AC", PADRAO_CINZA_ESCURO, c, 0, 0 );
		c.gridwidth = 1;
		adicionarBotao("-/+", PADRAO_CINZA_ESCURO, c, 2, 0);
		adicionarBotao("/", PADRAO_CINZA_ESCURO, c,  3, 0 );
		
		
		adicionarBotao("7", PADRAO_CINZA_CLARO, c, 0, 1 );
		adicionarBotao("8", PADRAO_CINZA_CLARO, c,  1, 1 );
		adicionarBotao("9", PADRAO_CINZA_CLARO, c,  2, 1 );
		adicionarBotao("*", PADRAO_CINZA_ESCURO, c,  3, 1 );
		
		adicionarBotao("4", PADRAO_CINZA_CLARO, c, 0, 2 );
		adicionarBotao("5", PADRAO_CINZA_CLARO, c,  1, 2 );
		adicionarBotao("6", PADRAO_CINZA_CLARO, c,  2, 2 );
		adicionarBotao("-", PADRAO_CINZA_ESCURO, c,  3, 2 );
		
		adicionarBotao("1", PADRAO_CINZA_CLARO, c, 0, 3 );
		adicionarBotao("2", PADRAO_CINZA_CLARO, c,  1, 3 );
		adicionarBotao("3", PADRAO_CINZA_CLARO, c,  2, 3 );
		adicionarBotao("+", PADRAO_CINZA_ESCURO, c,  3, 3 );
		
		c.gridwidth = 2;
		adicionarBotao("0", PADRAO_CINZA_CLARO, c,  0, 4 );
		c.gridwidth = 1;
		adicionarBotao(",", PADRAO_CINZA_CLARO, c,  2, 4 );
		adicionarBotao("=", PADRAO_LARANJA, c,  3, 4 );	
	}

	private void adicionarBotao(String Texto, Color Cor, GridBagConstraints c, int x, int y) {
		c.gridx = x;
		c.gridy = y;
		Botao botao = new Botao(Texto, Cor);
		botao.addActionListener(this);
		add(botao, c);
	}
	
	@Override
	public void actionPerformed(ActionEvent e) {
		if(e.getSource() instanceof JButton) {
			JButton botao = (JButton) e.getSource();
			Memoria.getInstancia().processarComando(botao.getText());
			}
		
	}
}
