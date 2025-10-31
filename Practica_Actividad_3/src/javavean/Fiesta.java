package javavean;

import java.time.LocalDateTime;

public class Fiesta {

	private String tipoFiesta;
	private int nInvitados;
	private int nBocadillos;
	private int nBebidas;
	private LocalDateTime fechaYHora;
	
	public Fiesta() {
		
	}

	public Fiesta(String tipoFiesta, int nInvitados, int nBocadillos, int nBebidas, LocalDateTime fechaYHora) {
		super();
		this.tipoFiesta = tipoFiesta;
		this.nInvitados = nInvitados;
		this.nBocadillos = nBocadillos;
		this.nBebidas = nBebidas;
		this.fechaYHora = fechaYHora;
	}
	
	public void FechaNueva(int anios, int meses, int dias, int hora, int minutos) {
		
		this.fechaYHora = LocalDateTime.of( anios, meses, dias, hora, minutos);
	}

	public String getTipoFiesta() {
		return tipoFiesta;
	}

	public void setTipoFiesta(String tipoFiesta) {
		this.tipoFiesta = tipoFiesta;
	}

	public int getnInvitados() {
		return nInvitados;
	}

	public void setnInvitados(int nInvitados) {
		this.nInvitados = nInvitados;
	}

	public int getnBocadillos() {
		return nBocadillos;
	}

	public void setnBocadillos(int nBocadillos) {
		this.nBocadillos = nBocadillos;
	}

	public int getnBebidas() {
		return nBebidas;
	}

	public void setnBebidas(int nBebidas) {
		this.nBebidas = nBebidas;
	}

	public LocalDateTime getFechaYHora() {
		return fechaYHora;
	}

	public void setFechaYHora(LocalDateTime fechaYHora) {
		this.fechaYHora = fechaYHora;
	}

	@Override
	public String toString() {
		return "Fiesta [tipoFiesta=" + tipoFiesta + ", nInvitados=" + nInvitados + ", nBocadillos=" + nBocadillos
				+ ", nBebidas=" + nBebidas + ", fechaYHora=" + fechaYHora + "]";
	}
	
}
