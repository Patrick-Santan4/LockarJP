package application;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

import entities.LojaFranquia;
import entities.LojaMatriz;

public class Program {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		
		List<LojaMatriz>  list =  new ArrayList<>();
		
		System.out.print("Digite a quantidade de reservas: ");
		
		int numReservas = sc.nextInt();
		
		for (int i = 0; i < numReservas; i++) {
			
			System.out.println("Reserva # " + i );
			System.out.print("É loja Franquia? (s/n) ");
			char ch = sc.next().charAt(0);
			
			System.out.print("Nome: ");
			sc.nextLine();
			String name = sc.nextLine();
			
			System.out.print("quantidade de dias: ");
			double diarias = sc.nextDouble();
			
			System.out.print("insira o valor da diaria: ");
			double vrTtotal = sc.nextDouble();
			
			if(ch == 's'){
				System.out.print("Valor Adicional a Ser pago: ");
				double valorAdicional = sc.nextDouble();
				
				list.add(new LojaFranquia(name, diarias, vrTtotal, valorAdicional));
			} else {
				LojaMatriz matriz = new LojaMatriz(name, diarias, vrTtotal);
				list.add(matriz);
			}
			
		}
		System.out.println();
		System.out.println("Subtotal: ");
		for (LojaMatriz lojaMatriz : list) {
			System.out.println(lojaMatriz.getName()+ "- $ " + String.format("%.2f", lojaMatriz.valorAcobrar()));
		}
		sc.close();
	}

}
