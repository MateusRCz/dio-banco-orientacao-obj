import java.util.List;
import java.util.ArrayList;
public class Banco {

	private String nome;
	private List<Conta> contas = new ArrayList<>();
	private List<Cliente> clientes = new ArrayList<>();

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public List<Conta> getContas() {
		return contas;
	}

	public void setContas(List<Conta> contas) {
		this.contas = contas;
	}

	public List<Cliente> getClientes() {
		return clientes;
	}

	public void adicionarConta(Conta conta){
		contas.add(conta);
		Cliente dono = conta.getCliente();
		if(!clientes.contains(dono)){
			clientes.add(dono);
		}
	}

	public void listarClientes(){
		for(Cliente cliente : clientes){
			System.out.println(cliente.getNome());
		}
	}


}
