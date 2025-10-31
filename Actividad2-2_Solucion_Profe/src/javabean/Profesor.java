package javabean;

public class Profesor extends Persona{
	
	private String competencias;
	
	public Profesor() {
		super();
	}
	
	

	public Profesor(String nif, String nombre, String direccion, String telefono, String competencias) {
		super(nif, nombre, direccion, telefono);
		this.competencias = competencias;
	}


	public String getCompetencias() {
		return competencias;
	}



	public void setCompetencias(String competencias) {
		this.competencias = competencias;
	}

	@Override
	public String toString() {
		return "Profesor [nif=" + getNif() + ", nombre=" + getNombre() + ", direccion=" + getDireccion()
				+ ", telefono=" + getTelefono() + ", competencias=" + competencias + "]";
	}

	@Override
	public String trabajar() {
		// TODO Auto-generated method stub
		return "Soy Profesor y tengo estas competencias : " + competencias;
	}
	
	public String ponerNotas() {
		return "me paso el dia corrigiendo y poniendo notas";
	}

}
