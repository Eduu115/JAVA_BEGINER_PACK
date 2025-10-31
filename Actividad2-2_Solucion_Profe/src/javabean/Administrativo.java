package javabean;

public class Administrativo extends Persona{
	
	private String tareas;
	
	public Administrativo() {
		super();
	}
	
	

	public Administrativo(String nif, String nombre, String direccion, String telefono, String tareas) {
		super(nif, nombre, direccion, telefono);
		this.tareas = tareas;
	}
	
	public String getTareas() {
		return tareas;
	}
	
	public void setTareas(String tareas) {
		this.tareas = tareas;
	}
	


	@Override
	public String toString() {
		return "Administrativo [nif=" + getNif() + ", nombre=" + getNombre() + ", direccion="
				+ getDireccion() + ", telefono=" + getTelefono() + ", tareas=" + tareas + "]";
	}



	@Override
	public String trabajar() {
		// TODO Auto-generated method stub
		return "Yo hago todas estas tareas : " + tareas; 
	}
	
	public String gestionarMatriculas() {
		return "Me paso la vida gestionando las matriculas de todos los alumnos";
	}
	

}
