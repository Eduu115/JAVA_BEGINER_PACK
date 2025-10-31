package javavean;


import java.time.LocalDateTime;

public class Fiesta {

	//ATR
	private String tipoFiesta;
	private String direccion;
	private int bocadillos;
	private int bebidas;
	private int invitados;
	private LocalDateTime fecha;
	
	//Getter&setters
	public String getTipoFiesta() {
		return tipoFiesta;
	}
	public void setTipoFiesta(String tipoFiesta) {
		this.tipoFiesta = tipoFiesta;
	}
	public String getDireccion() {
		return direccion;
	}
	public void setDireccion(String direccion) {
		this.direccion = direccion;
	}
	public int getBocadillos() {
		return bocadillos;
	}
	public void setBocadillos(int bocadillos) {
		this.bocadillos = bocadillos;
	}
	public int getBebidas() {
		return bebidas;
	}
	public void setBebidas(int bebidas) {
		this.bebidas = bebidas;
	}
	public int getInvitados() {
		return invitados;
	}
	public void setInvitados(int invitados) {
		this.invitados = invitados;
	}
	
	public LocalDateTime getFecha() {
		return fecha;
	}
	public void setFecha(LocalDateTime fecha) {
		this.fecha = fecha;
	}
	//constructor
	
	public Fiesta(String tipoFiesta, String direccion, int bocadillos, int bebidas, int invitados,
			LocalDateTime fecha) {
		super();
		this.tipoFiesta = tipoFiesta;
		this.direccion = direccion;
		this.bocadillos = bocadillos;
		this.bebidas = bebidas;
		this.invitados = invitados;
		this.fecha = fecha;
	}
	
	public Fiesta() {
		super();
	}
	
	//override
	@Override
	public String toString() {
		return "Fiesta [tipoFiesta=" + tipoFiesta + ", direccion=" + direccion + ", bocadillos=" + bocadillos
				+ ", bebidas=" + bebidas + ", invitados=" + invitados + ", fecha=" + fecha + "]";
	}
		
	//Met
	public void invitar() {
	
		invitados ++;
				
	}
	

	public void cancelarInvitacion() {
		
		invitados --;
		
	}
	
	public void invitar(int pCantidadInvitados ) {
		
		invitados += pCantidadInvitados;
		
	}
	
	public void cancelarInvitacion(int pCantidadCancelados ) {
		
		invitados -= pCantidadCancelados;
		
	}
	
	public int precioFiesta() {
		
		return (5 * invitados + 2*bebidas+ 3*bocadillos );
		
	}
	
	 public void FechaEjemplo(int anio, int mes, int dia, int hora, int minuto) {
	        this.fecha = LocalDateTime.of(anio, mes, dia, hora, minuto);
	    }
	
    
	
}
