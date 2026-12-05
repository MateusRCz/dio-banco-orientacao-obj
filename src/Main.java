
public class Main {

	public static void main(String[] args) {
		Cliente venilton = new Cliente();
		Cliente mateus = new Cliente();
		venilton.setNome("Venilton");
		mateus.setNome("mateus");

		Banco banco = new Banco();

		Conta cc = new ContaCorrente(venilton);
		Conta poupanca = new ContaPoupanca(venilton);

		Conta cc1 = new ContaCorrente(mateus);
		Conta poupanca1 = new ContaPoupanca(mateus);

		banco.adicionarConta(poupanca);
		banco.adicionarConta(cc);

		banco.adicionarConta(cc1);
		banco.adicionarConta(poupanca1);

		banco.listarClientes();
		cc.depositar(100);
		cc.transferir(100, poupanca);
		
		cc.imprimirExtrato();
		poupanca.imprimirExtrato();
	}

}
