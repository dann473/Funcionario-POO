
public class Aplicacao {
	public static void main(String[] args) {
        Gerente gerente = new Gerente("Carlos");
        Funcionario funcionario = new Funcionario("Ana");

        gerente.aprovarFolga(funcionario, "20/05/2026");
    }

}
