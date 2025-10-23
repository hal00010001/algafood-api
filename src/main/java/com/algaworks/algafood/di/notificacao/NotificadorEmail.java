package com.algaworks.algafood.di.notificacao;

import org.springframework.stereotype.Component;

import com.algaworks.algafood.di.modelo.Cliente;


//@Primary
//@Qualifier("normal")

@TipoDoNotificador(NivelUrgencia.NORMAL)
@Component
public class NotificadorEmail implements Notificador {
	
	
	@Override
	public void notificar(Cliente cliente, String mensagem) {		
		System.out.printf("Notificando %s através do e-mail %s: %s\n", cliente.getNome(), cliente.getEmail(), mensagem);
	}
	
	/*
	 * private boolean caixaAlta; private String hostServidorSmtp;
	 * 
	 * public NotificadorEmail(String hostServidorSmtp) { this.hostServidorSmtp =
	 * hostServidorSmtp; System.out.println("Notificador Email"); }
	 */
	 
	/*
	 * @Override public void notificar(Cliente cliente, String mensagem) {
	 * if(this.caixaAlta) { mensagem = mensagem.toUpperCase(); }
	 * System.out.printf("Notificando %s através do e-mail %s: %s\n",
	 * cliente.getNome(), cliente.getEmail(), mensagem); }
	 */
	
	/*
	 * public void setCaixaAlta(boolean caixaAlta) { this.caixaAlta = caixaAlta; }
	 */

}