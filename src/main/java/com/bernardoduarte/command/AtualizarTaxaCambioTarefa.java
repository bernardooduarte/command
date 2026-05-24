package com.bernardoduarte.command;

public class AtualizarTaxaCambioTarefa implements TarefaTaxaCambio {

	private final GerenciadorTaxaCambio gerenciador;
	private final String moeda;
	private final double novoValorEmReais;
	private Double valorAnterior;

	public AtualizarTaxaCambioTarefa(GerenciadorTaxaCambio gerenciador, String moeda, double novoValorEmReais) {
		this.gerenciador = gerenciador;
		this.moeda = moeda;
		this.novoValorEmReais = novoValorEmReais;
	}

	@Override
	public void executar() {
		for (TaxaCambio taxa : gerenciador.listarTaxas()) {
			if (taxa.getMoeda().equalsIgnoreCase(moeda)) {
				valorAnterior = taxa.getValorEmReais();
				break;
			}
		}
		gerenciador.atualizarTaxa(moeda, novoValorEmReais);
	}

	@Override
	public void cancelar() {
		if (valorAnterior != null) {
			gerenciador.atualizarTaxa(moeda, valorAnterior);
		}
	}
}
