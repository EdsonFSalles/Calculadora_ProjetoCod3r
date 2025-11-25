package br.com.cod3r.calc.Modelo;

import java.util.ArrayList;
import java.util.List;

import javax.security.auth.callback.TextOutputCallback;

public class Memoria {
	private enum TipoComando{
		ZERAR, NUMERO, DIV, MULT, SUB, SOMA, IGUAL, VIRGULA, ALTERARSINAL;
	};
	
	private TipoComando ultimaOperacao = null;
	private boolean substituir = false;
	private String textoAtual = "";
	private String textoBuffer = "";	
	
	
	private static Memoria instancia = new Memoria();
	private final List<MemoriaObservador> Observadores = new ArrayList<>();

	private Memoria() {
		
	}
	
	public static Memoria getInstancia() {
		return instancia;
	}
	
	public void RegistrarObs(MemoriaObservador e) {// para haver o registro a interface foi instanciada
		Observadores.add(e); // a uma lista add a varialvel que sera notificada
	}
	
	public String getTextoAtual() {
		return textoAtual.isEmpty() ? "0" : textoAtual;
	}
	
	public void processarComando(String texto) {
		
		TipoComando tipoComando = detectarTipoComando(texto);// para usar melhor os recursos no enum
		//podemos fazer uma relação de igualdade com  outra variavel enum
		
		if(tipoComando == null) {
			return;
		}else if(tipoComando == TipoComando.ZERAR) {
			textoAtual = "";
			textoBuffer = "";
			substituir = false;
			ultimaOperacao = null;
		}else if(tipoComando == TipoComando.NUMERO || tipoComando == TipoComando.VIRGULA) {
			textoAtual = substituir ? texto : textoAtual + texto;
			substituir = false;
		}else if(tipoComando == TipoComando.ALTERARSINAL) {	
			Double TextoAtual = Double.parseDouble(textoAtual.replace(",", "."));
				if(TextoAtual < 0) {
					TextoAtual = TextoAtual * -1;
				}else if(TextoAtual > 0) {
					TextoAtual = TextoAtual * -1;
				}
			texto = Double.toString(TextoAtual).replace(".", ",");
			textoAtual = texto;
			boolean verificar = textoAtual.endsWith(",0");
			textoAtual= verificar ? textoAtual.replace(",0", "") : textoAtual;
			
		
		}else {
			substituir = true;
			textoAtual = obterResultadoOperacao();
			textoBuffer = textoAtual;
			ultimaOperacao = tipoComando;
		}
		
		
		Observadores.forEach(o -> o.valorAlterado(getTextoAtual()));
	}

	private String obterResultadoOperacao() {
		if(ultimaOperacao == null) {
			return textoAtual;
		}
		double resultado = 0;
		double numeroBuffer = Double.parseDouble(textoBuffer.replace(",", "."));
		double numeroAtual = Double.parseDouble(textoAtual.replace(",", "."));
		
		if(ultimaOperacao == TipoComando.SOMA) {
			resultado = numeroBuffer + numeroAtual;			
		}else if(ultimaOperacao == TipoComando.SUB) {
			resultado = numeroBuffer - numeroAtual;			
		}else if(ultimaOperacao == TipoComando.MULT) {
			resultado = numeroBuffer * numeroAtual;			
		}else if(ultimaOperacao == TipoComando.DIV) {
			resultado = numeroBuffer / numeroAtual;
		}
		
		String ResultadoString = Double.toString(resultado).replace(".", ",");
		boolean inteiro = ResultadoString.endsWith(",0");
		return inteiro ? ResultadoString.replace(",0", ""): ResultadoString;
	}

	private TipoComando detectarTipoComando(String texto) {
		
		if(textoAtual.isEmpty() && texto == "0") {
			return null;
		}
		
		try {
			Integer.parseInt(texto);
			return TipoComando.NUMERO;
		} catch (NumberFormatException e) {
			if("AC".equals(texto)) {
				return TipoComando.ZERAR;
			}else if("/".equals(texto)) {
				return TipoComando.DIV;
			}else if("*".equals(texto)) {
				return TipoComando.MULT;
			}else if("-".equals(texto)) {
				return TipoComando.SUB;
			}else if("+".equals(texto)) {
				return TipoComando.SOMA;
			}else if("=".equals(texto)) {
				return TipoComando.IGUAL;
			}else if(",".equals(texto) && !textoAtual.contains(",")){
				return TipoComando.VIRGULA;
			}else if("-/+".equals(texto)) {
				return TipoComando.ALTERARSINAL;	
			}
			
		}		
		return null;
	}
}
