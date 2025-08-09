package Negocio;

import Util.Diversos;

public class NPago extends Consulta {
	
	public float valorF() 
	{
		float valor = getValorB();
		
		if(getDuracao() > 30)
		{
			valor-=valor*0.22;
		}
		else if(getDuracao() > 20)
		{
			valor += valor*0.1;
		}
		else if(getDuracao() >= 10)
		{
			valor+= valor*0.01;
		}
		
        return valor;   
	}
	
	public String relatorio() 
	{
		
		String resp = super.relatorio();
		
		resp += "Sendo o valor não pago de " + Diversos.doisDigitos(1).format(valorF()) + '\n';
		
		return resp;
		
	}

}
