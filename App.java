package appecomerce;
import java.util.Scanner;

public class App {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Loja");
		System.out.println("Digite o tamanho do carrinho: ");
		int tm = sc.nextInt();
		sc.nextLine();
		
		Carrinho car = new Carrinho(tm);
		
		System.out.println("Deseja aplicar cupon?(y/n)");
		char choice = sc.next().charAt(0);
		
		if (choice == 'y') {
			System.out.println("De quanto?");
			double desconto = sc.nextDouble();
			sc.nextLine();
			car.setDesconto(1 - desconto);
		}
		
		for (int i = 0; i < car.getQuantidade(); i++) {
			System.out.println("Digite o nome do produto:");
			String nome = sc.nextLine();
			System.out.println("Digite o preço do produto:");
			double preco = sc.nextDouble();
			sc.nextLine();
			
			Produto prod = new Produto(nome, preco);
			car.adicionarProduto(prod);
			
		}
		
		car.listarProdutos();
		System.out.println("Total bruto: " + car.calculaTotal());
		System.out.println("Com desconto:" + "(" + car.getDesconto() * 100 + "%" + ") " + car.calculaTotal() * car.getDesconto());
		sc.close();
		
	}
}
