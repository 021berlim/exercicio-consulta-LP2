package Negocio;

import Util.Diversos;

public abstract class Consulta {
    private int numero;
    private String nome;
    private String medico;
    private String especial;
    private char turno;
    private String data;
    private int duracao;
    private float valorB;
    private boolean pago;
   
    
    
    public int getNumero() {
		return numero;
	}

	public void setNumero(int numero) {
		this.numero = numero;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public String getMedico() {
		return medico;
	}

	public void setMedico(String medico) {
		this.medico = medico;
	}

	public String getEspecial() {
		return especial;
	}

	public void setEspecial(String especial) {
		this.especial = especial;
	}

	public char getTurno() {
		return turno;
	}

	public void setTurno(char turno) {
		this.turno = turno;
	}

	public String getData() {
		return data;
	}

	public void setData(String data) {
		this.data = data;
	}

	public int getDuracao() {
		return duracao;
	}

	public void setDuracao(int duracao) {
		this.duracao = duracao;
	}

	public float getValorB() {
		return valorB;
	}

	public void setValorB(float valorB) {
		this.valorB = valorB;
	}

	public boolean isPago() {
		return pago;
	}

	public void setPago(boolean pago) {
		this.pago = pago;
	}

	public abstract float valorF();
  
    public String relatorio() {
	    String resp = "";
		  
	    resp+= nome + "Com o numero" + numero+ "\n" ;	
	    resp+= "Consultando na especialidade" + especial + "com o medico" + "\n";
	    resp+= "No turno da";
	    
	    switch(turno)
	    {
	    	case 'M': resp+= "Manhã";
	    	case 'T': resp+= "Tarde";
	    	case 'N': resp+= "Noite";
	    }
	    
	    resp+= " sendo realizado na data de" + data;
	    resp+= "\n Com a duração de" + duracao + "minuto(s) \n";
	    resp+= "Sendo o valor básico de " + Diversos.doisDigitos(1).format(valorB) + "\n";
	    resp+= (pago ? "Estando pago":"Não estando pago") + "\n";
	    
	    
	    return resp;
    }   

}
