package CursoJava;

public class Fundamentos {
	public static void main(String[] args) {
		String nome;
		nome = "Andre";
		int idade = 20;
		char sexo = 'M';
		double temperatura = 30.8;
		boolean arCondicionado = false;
		
		System.out.println("nome: " + nome);
		System.out.println("idade: " + idade);
		System.out.println("sexo" + sexo);
		System.out.println("temperatura" + temperatura);
		System.out.println("ar condicionado" + arCondicionado);
		
		System.out.println("");
		System.out.println("----------------");
		System.out.println("Operadores Aritimeticos e Atribuições");
		System.out.println("Exemplos:");
		
		int i = 10;
		System.out.println("i = " + i);
		System.out.println(i + " + 5 | i = " + (i+5));
		System.out.println(i + " - 5 | i = " + (i-5));
		System.out.println(i + " * 5 | i = " + (i*5));
		System.out.println(i + " / 5 | i = " + (i/5));
		System.out.println(i + " % 5 | i = " + (i%5));
		System.out.println("i += 5 | i = " + (i+=5));
		System.out.println("i -= 5 | i = " + (i-=5));
		
		i++;/*soma 1*/
		System.out.println("i++  | i = " + i);
		i--;/*soma 1*/
		System.out.println("i--  | i = " + i);
		
		System.out.println("");
		System.out.println("----------------");
		System.out.println("Estrutura de Controle");
		System.out.println("Estrutura de Controle Condicional");
		System.out.println("Exemplos 1: Uso do 'IF'");
		
		
		if(sexo == 'M') {
			System.out.println("Alistamento Militar");
		}
		
		
		System.out.println("");
		System.out.println("Exemplo 2 Uso do 'IF-ELSE'");
		if(idade < 18) {
			System.out.println("Menor de idade");
		}else {
			System.out.println("Maior de idade");
		}
		
		
		System.out.println("");
		System.out.println("Exemplo 3 Uso do 'IF-ELSE'");
		
		idade = 25;
		
		if(idade < 16) {
			System.out.println("Proibido votar");
		}else if(idade > 18 && idade <=70) {
			System.out.println("Obrigatório votar");
		}else if(idade ==16 || idade == 17 || idade > 70) {
			System.out.println("voto facultativo");
		}
				
	}
}