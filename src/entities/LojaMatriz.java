package entities;

public class LojaMatriz {
	private String Name;
	private double quantDias;
	private double valorDiaria;
	
	
	public double getQuantDias() {
		return quantDias;
	}

	public void setQuantDias(double quantDias) {
		this.quantDias = quantDias;
	}

	public double getValorDiaria() {
		return valorDiaria;
	}

	public void setValorDiaria(double valorDiaria) {
		this.valorDiaria = valorDiaria;
	}

	public LojaMatriz(String name, double quantDias, double valorDiaria) {
		super();
		Name = name;
		this.quantDias = quantDias;
		this.valorDiaria = valorDiaria;
	}

	public LojaMatriz() {	
	}

	public LojaMatriz(String name) {	
		Name = name;
	}

	public String getName() {
		return Name;
	}

	public void setName(String name) {
		Name = name;
	}
	
	public double valorAcobrar() {
		return quantDias*valorDiaria;
	}
	
	
	
	
}
