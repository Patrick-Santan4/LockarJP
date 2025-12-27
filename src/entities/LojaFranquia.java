package entities;

public class LojaFranquia extends LojaMatriz {
	private double taxaAdicional;

	
	public LojaFranquia(String name, double quantDias, double valorDiaria, double taxaAdicional) {
		super(name, quantDias, valorDiaria);
		this.taxaAdicional = taxaAdicional;
	}

	public double getTaxaAdicional() {
		return taxaAdicional;
	}

	public void setTaxaAdicional(double taxaAdicional) {
		this.taxaAdicional = taxaAdicional;
	}
	
	@Override
	public double valorAcobrar() {
		return super.valorAcobrar() + taxaAdicional*1.15;
	}
	
	
}
