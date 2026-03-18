package seguros;

import contas.Contas;

public class SeguroPessoaFisica extends Contas {

	public static void main(String[] args) {
		SeguroPessoaFisica cc3 = new SeguroPessoaFisica();
		cc3.setClientes  ("Jonas Pereira");
		cc3.setSaldo (999999999);
		
		System.out.println("Cliente: " + cc3.getClientes());
		cc3.exibirSaldo();
		
		
		
			

	}

}
