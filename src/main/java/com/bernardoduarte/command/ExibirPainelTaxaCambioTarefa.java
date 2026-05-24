package com.bernardoduarte.command;

public class ExibirPainelTaxaCambioTarefa implements TarefaTaxaCambio {

	private final GerenciadorTaxaCambio gerenciador;

	public ExibirPainelTaxaCambioTarefa(GerenciadorTaxaCambio gerenciador) {
		this.gerenciador = gerenciador;
	}

	@Override
	public void executar() {
		gerenciador.exibirPainel();
	}

	@Override
	public void cancelar() {
		System.out.println("Exibicao da taxa de cambio cancelada.");
	}
}
