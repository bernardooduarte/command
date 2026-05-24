package com.bernardoduarte.command;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class CommandApplicationTests {

	@Test
	void contextLoads() {
	}

	@Test
	void deveExecutarTarefasDeRegistroEAtualizacao() {
		GerenciadorTaxaCambio gerenciador = new GerenciadorTaxaCambio();
		CentralTaxaCambio central = new CentralTaxaCambio();

		central.adicionarTarefa(new RegistrarTaxaCambioTarefa(gerenciador, "USD", 5.17));
		central.adicionarTarefa(new RegistrarTaxaCambioTarefa(gerenciador, "EUR", 5.62));
		central.adicionarTarefa(new AtualizarTaxaCambioTarefa(gerenciador, "USD", 5.30));

		central.executarTarefas();

		assertEquals(2, gerenciador.listarTaxas().size());
		assertEquals(5.30, gerenciador.listarTaxas().get(0).getValorEmReais());
	}

	@Test
	void deveCancelarTarefas() {
		GerenciadorTaxaCambio gerenciador = new GerenciadorTaxaCambio();
		CentralTaxaCambio centralRegistro = new CentralTaxaCambio();
		centralRegistro.adicionarTarefa(new RegistrarTaxaCambioTarefa(gerenciador, "GBP", 6.55));
		centralRegistro.executarTarefas();

		CentralTaxaCambio centralAtualizacao = new CentralTaxaCambio();
		centralAtualizacao.adicionarTarefa(new AtualizarTaxaCambioTarefa(gerenciador, "GBP", 6.90));
		centralAtualizacao.executarTarefas();
		centralAtualizacao.cancelarTarefas();

		assertEquals(1, gerenciador.listarTaxas().size());
		assertEquals(6.55, gerenciador.listarTaxas().get(0).getValorEmReais());
	}

	@Test
	void deveExibirPainelAoExecutarTarefa() {
		GerenciadorTaxaCambio gerenciador = new GerenciadorTaxaCambio();
		gerenciador.registrarTaxa("USD", 5.17);
		gerenciador.registrarTaxa("EUR", 5.62);
		ExibirPainelTaxaCambioTarefa tarefa = new ExibirPainelTaxaCambioTarefa(gerenciador);
		ByteArrayOutputStream saida = new ByteArrayOutputStream();
		PrintStream saidaOriginal = System.out;

		try {
			System.setOut(new PrintStream(saida, true));
			assertDoesNotThrow(tarefa::executar);
		} finally {
			System.setOut(saidaOriginal);
		}

		String painel = saida.toString();
		assertTrue(painel.contains("Gerenciador de Taxa de Cambio (Command)"));
		assertTrue(painel.contains("Moeda: USD | Taxa: US$ 5.17"));
		assertTrue(painel.contains("Moeda: EUR | Taxa: EUR 5.62"));
	}

	@Test
	void deveLancarExcecaoParaMoedaNaoSuportada() {
		GerenciadorTaxaCambio gerenciador = new GerenciadorTaxaCambio();

		assertThrows(IllegalArgumentException.class, () -> gerenciador.registrarTaxa("JPY", 1.0));
	}
}
