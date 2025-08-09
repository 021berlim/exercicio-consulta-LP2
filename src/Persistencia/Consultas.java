package Persistencia;

import java.util.ArrayList;
import java.util.List;
import Negocio.Consulta;
import Util.Diversos;

public class Consultas {
	 private List<Consulta> consulta;
	   
	  public Consultas() { //método construtor inicializa o vetor
		  consulta = new ArrayList<>();
	  }
	  /*
	   * vetor dinâmico de objetos, não possui limite de dimensão 
	   * guarda em cada posição os dados de um Consulta
	  */
      
	 public Consulta getConsulta(int posi)
	 {
		 return consulta.get(posi);
	 }
		 
	 public void setConsulta(Consulta consulta, char opcao)
	 {
		 int posi = pesquisa(consulta.getNumero());
		 
		 switch(opcao)
		 {
		 	case 'A': 
		 		this.consulta.set(posi,consulta); 
			break;
		 	case 'E': 
		 		this.consulta.remove(posi); 
		 		break;
		 	case 'I': 
		 		this.consulta.add(consulta); 
		 	break;
		 }
		 
	 }
	 
	 public int getTotal()
	 {
		 return consulta.size();
	 }
	 
	 public int pesquisa(int numero)
	 {
		 int p = 0;
		 boolean achou = false;
		 
		 while(p<getTotal() && !achou)
		 {
			 if(getConsulta(p).getNumero() == numero)
			 {
				 achou = true;
			 }
			 else 
			 {
				 p++;
			 }
		 }
		 
		 return p;
	 }
	 
	 public float totArre()
	 {
		 float totA = 0;
		 
		 for(int p = 0; p < getTotal(); p++)
		 {
			 totA = getConsulta(p).valorF();
		 }
		 
		 return totA;
	 }
	 
	  public String relatorioGeral() {
		  String resp = "";
			  
		  for (int p = 0; p < getTotal(); p++) {
	            resp += getConsulta(p).relatorio();
				resp += "\n____________________________________________\n\n";
		  }
		  if (getTotal() > 0)
			  resp += "Total arrecadado é de " + Diversos.doisDigitos(1).format(totArre());
		 
		  return !resp.isEmpty() ? resp : "                                        Inexistência de Consultas";		  
	  }
		  
}
