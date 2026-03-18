package contas;

public class Contas {
	//Atributos
	private String clientes;
	private double saldo;
	
	public String getClientes() {
		return clientes;
	}
	
	public void setClientes(String clientes) {
		this.clientes = clientes;
	}
	
	public double getSaldo() {
		return saldo;
	}
	
	public void setSaldo(double saldo) {
		this.saldo = saldo;
	}
	
	
	//Construtor
	public Contas() {
		System.out.println("Agencia 0123@senac");
	}
	
	//Método
	 public void exibirSaldo() {
		System.out.println("Saldo: R$ " + saldo);
	}
	 
	 void sacar(double valor) {
		 saldo -= valor;
		 System.out.println("Débito: " + valor);
		 
	 }
	 
	 void depositar(double valor) {
		 saldo += valor;
		 System.out.println("Crédito: " + valor);
	 }
	 
	 void transferir(Contas destino, double valor) {
		 this.sacar(valor);
		 destino.depositar(valor);
		 System.out.println("Transferencia: R$ " + valor);
	 }
		 
		 double soma(double cc1, double cc2) {
			 double total = cc1 + cc2;
			 return total;
		 }
		 
	 }

