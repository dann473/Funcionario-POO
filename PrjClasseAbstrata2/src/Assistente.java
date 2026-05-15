
public class Assistente extends Funcionario {
	public Assistente(String nome) {
		super(nome);
	}
	
	public void listarDados() {
		System.out.println(getNome());
		System.out.println(getSalario());
	}
	
}
