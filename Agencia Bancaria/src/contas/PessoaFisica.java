package contas;

public class PessoaFisica {

	public static void main(String[] args) {
		Contas cc1 = new Contas();
		
		cc1.setClientes ("André Luiz Matos Pereira");
				cc1.setSaldo (9999999);
				
				System.out.println("Cliente: " + cc1.getClientes());
				cc1.exibirSaldo();
				
				cc1.sacar(1000);
				cc1.exibirSaldo();
				
				System.out.println("");
				System.out.println("----------------------------------");
				
				
				Contas cc2 = new Contas();
				
				cc2.setClientes  ("Sephora Matos");
						cc2.setSaldo  (9999999);
						
						System.out.println("Cliente: " + cc2.getClientes());
						cc2.exibirSaldo();
						
						cc2.depositar(1000);
						cc1.exibirSaldo();
						

						System.out.println("");
						System.out.println("----------------------------------");
						System.out.println("Transferencia");
						System.out.println("Cliente: " + cc2.getClientes());
						System.out.println("Favorecido: " + cc1.getClientes());
						
						cc2.transferir(cc1, 500);
						System.out.println("");
						
						System.out.println("Cliente: " + cc2.getClientes());
						cc2.exibirSaldo();
						
						System.out.println("Cliente: " + cc1.getClientes());
						cc1.exibirSaldo();
						
						System.out.println("");
						System.out.println("----------------------------------");
						System.out.println("Relatório Gerencial");
						
						Contas gerente = new Contas();
						double relatorio = gerente.soma(cc1.getSaldo(), cc2.getSaldo());
						
						System.out.println("Saldo total nas contas: " + relatorio);
						
		

	}

}
