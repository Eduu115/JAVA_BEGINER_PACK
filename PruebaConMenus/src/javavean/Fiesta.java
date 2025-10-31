package javavean;

public class Fiesta {
	//atribSetting
	private int codigo;
	private String tipo;
	private String direccion;
	private int invitados;
	private int comida;
	private int bebida;
	private String fecha;
	public static final int PRECIO_COMIDA = 5;
	public static final int PRECIO_BEBIDA = 3;
	public static final int PRECIO_INVITADOS = 8;

	
	
	//constructorMethods
	
	public Fiesta(int codigo, String tipo, String direccion, int invitados, int comida, int bebida, String fecha) {
		super();
		this.codigo = codigo;
		this.tipo = tipo;
		this.direccion = direccion;
		this.invitados = invitados;
		this.comida = comida;
		this.bebida = bebida;
		this.fecha = fecha;
	}
	
	public Fiesta() {
		super();
	}

	
	//getter&setters
	
	public int getCodigo() {
		return codigo;
	}

	public void setCodigo(int codigo) {
		this.codigo = codigo;
	}

	public String getTipo() {
		return tipo;
	}

	public void setTipo(String tipo) {
		this.tipo = tipo;
	}

	public String getDireccion() {
		return direccion;
	}

	public void setDireccion(String direccion) {
		this.direccion = direccion;
	}

	public int getInvitados() {
		return invitados;
	}

	public void setInvitados(int invitados) {
		this.invitados = invitados;
	}

	public int getComida() {
		return comida;
	}

	public void setComida(int comida) {
		this.comida = comida;
	}

	public int getBebida() {
		return bebida;
	}

	public void setBebida(int bebida) {
		this.bebida = bebida;
	}

	public String getFecha() {
		return fecha;
	}

	public void setFecha(String fecha) {
		this.fecha = fecha;
	}

	
	//inheritTostr
	
	@Override
	public String toString() {
		return "Fiesta [codigo=" + codigo + ", tipo=" + tipo + ", direccion=" + direccion + ", invitados=" + invitados
				+ ", comida=" + comida + ", bebida=" + bebida + ", fecha=" + fecha + "]";
	}
	
	
	//ownMethods
	
	public void invitar() {
		invitados ++;
	}
	public void invitar(int pinvitados) {
		invitados += pinvitados;
	}
	
	public void cancelarInvitacion() {
		invitados --;
	}
	public void cancelarInvitacion(int pCancelados) {
		invitados -= pCancelados;
	}
	
	public int precioFiesta() {
		int precio = comida*PRECIO_COMIDA + invitados*PRECIO_INVITADOS + bebida*PRECIO_BEBIDA;
		return precio;
	}
	
	
}
