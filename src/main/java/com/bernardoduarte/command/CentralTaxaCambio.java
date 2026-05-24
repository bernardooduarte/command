package com.bernardoduarte.command;

import java.util.ArrayList;
import java.util.List;

public class CentralTaxaCambio {

	private final List<TarefaTaxaCambio> tarefas = new ArrayList<>();

	public void adicionarTarefa(TarefaTaxaCambio tarefa) {
		tarefas.add(tarefa);
	}

	public void executarTarefas() {
		for (TarefaTaxaCambio tarefa : tarefas) {
			tarefa.executar();
		}
	}

	public void cancelarTarefas() {
		for (int indice = tarefas.size() - 1; indice >= 0; indice--) {
			tarefas.get(indice).cancelar();
		}
		tarefas.clear();
	}
}
