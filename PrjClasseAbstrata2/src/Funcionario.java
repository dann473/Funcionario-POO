
public class Funcionario {
	private String nome;
	private double salario;
	private boolean folgaAprovada;
	
	
	public Funcionario(String nome) {
		this.nome = nome;
		this.folgaAprovada = false;
	}
	
	public boolean isFolgaAprovada() {
		return folgaAprovada;
	}
	
	public void setFolgaAprovada(boolean folgaAprovada) {
		this.folgaAprovada = folgaAprovada;
	}
	
	public String getNome() {
		return nome;
	}
	public void setNome(String nome) {
		this.nome = nome;
	}
	public double getSalario() {
		return salario;
	}
	public void setSalario(double salario) {
		this.salario = salario;
	}


}
