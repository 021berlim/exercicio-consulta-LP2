package Negocio;

import Util.Diversos;

public class Pago extends Consulta {
	
	public float valorF() {
		float valor = getValorB();
	    
		switch(getTurno())
		{
		case 'M': valor+=valor*0.11;
		case 'T': valor+=valor*0.09;
		case 'N': valor+=valor*0.01;
		}
		if(getEspecial().equalsIgnoreCase("NeuroCirurgia") || getEspecial().equalsIgnoreCase("Pediatra"))
		{
			valor-=valor*0.01;
		}
	    return valor;   
	}
	
	public String relatorio() {
		String resp = super.relatorio();
		
		resp += "Sendo o valor pago de " + Diversos.doisDigitos(1).format(valorF()) + '\n';
		
		return resp;
		
	}

}
