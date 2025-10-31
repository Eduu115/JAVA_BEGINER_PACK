package javabean;

public class Alumno extends Persona{
	
	private String curso;
	
	public Alumno() {
		super();
	}
	
	

	public Alumno(String nif, String nombre, String direccion, String telefono, String curso) {
		super(nif, nombre, direccion, telefono);
		this.curso = curso;
	}
	
	



	public String getCurso() {
		return curso;
	}



	public void setCurso(String curso) {
		this.curso = curso;
	}

	

	@Override
	public String toString() {
		return "Alumno [nif=" + getNif() + ", nombre=" + getNombre() + ", direccion=" + getDireccion()
				+ ", telefono=" + getTelefono() + ", curso=" + curso + "]";
	}



	@Override
	public String trabajar() {
		// TODO Auto-generated method stub
		return "me llamo : " + getNombre() + " y estoy en : " + curso;
	}
	
	public String hacerExamen() {
		return "Estoy de examenes de la ordinaria de : " + curso;
	}
	
	

}
