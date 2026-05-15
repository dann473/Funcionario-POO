public class Gerente extends Funcionario {

    public Gerente(String nome) {
        super(nome);
    }

    public void aprovarFolga(Funcionario funcionario, String dataFolga) {
        funcionario.setFolgaAprovada(true);
        System.out.println("O gerente " + getNome() +
                " aprovou a folga de " +
                funcionario.getNome() +
                " para o dia " + dataFolga);
    }


	public void listarDados() {
		System.out.println(getNome());
		System.out.println(getSalario());
	}
	
}
