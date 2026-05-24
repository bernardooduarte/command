package com.bernardoduarte.command;

public class RegistrarTaxaCambioTarefa implements TarefaTaxaCambio {

	private final GerenciadorTaxaCambio gerenciador;
	private final String moeda;
	private final double valorEmReais;
	private TaxaCambio taxaRegistrada;

	public RegistrarTaxaCambioTarefa(GerenciadorTaxaCambio gerenciador, String moeda, double valorEmReais) {
		this.gerenciador = gerenciador;
		this.moeda = moeda;
		this.valorEmReais = valorEmReais;
	}

	@Override
	public void executar() {
		taxaRegistrada = gerenciador.registrarTaxa(moeda, valorEmReais);
	}

	@Override
	public void cancelar() {
		if (taxaRegistrada != null) {
			gerenciador.removerTaxa(taxaRegistrada.getMoeda());
		}
	}
}
