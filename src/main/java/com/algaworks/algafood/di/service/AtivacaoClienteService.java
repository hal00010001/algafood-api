package com.algaworks.algafood.di.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

import com.algaworks.algafood.di.modelo.Cliente;
import com.algaworks.algafood.di.notificacao.NivelUrgencia;
import com.algaworks.algafood.di.notificacao.Notificador;
import com.algaworks.algafood.di.notificacao.TipoDoNotificador;

import java.util.List;

@Component
public class AtivacaoClienteService {

//	@Autowired(required = false)
	/*
	 * @Autowired private List<Notificador> notificadores;
	 */

	// O Qualifier aponta pra qual atalho o bean está chamando
	//	Se quiser enviar pelos dois beans, basta criar um List<Notificador> ao invés de um Notificador nesta classe que está chamando o bean
	
	@TipoDoNotificador(NivelUrgencia.URGENTE)
	@Autowired
	private Notificador notificador;

	/*
	 * public void ativar(Cliente cliente) {
	 * 
	 * cliente.ativar();
	 * 
	 * for(Notificador notificador : notificadores) { notificador.notificar(cliente,
	 * "Seu cadastro no sistema está ativo!"); }
	 * 
	 * }
	 */

	
	  public void ativar(Cliente cliente) {
	  
		  cliente.ativar();
		  
		  if(notificador != null) { notificador.notificar(cliente,
		  "Seu cadastro no sistema está ativo!"); } else {
		  System.out.printf("Não existe notificador, mas cliente foi ativado"); 
	  	}
	  
	  }
	 

	/*
	 * @Autowired public AtivacaoClienteService(Notificador notificador) {
	 * this.notificador = notificador; System.out.println("AtivacaoClienteService: "
	 * + notificador); }
	 * 
	 * public AtivacaoClienteService(String qualquer) { this.notificador =
	 * notificador; }
	 */

	/*
	 * @Autowired public void setNotificador(Notificador notificador) {
	 * this.notificador = notificador; }
	 */

}
