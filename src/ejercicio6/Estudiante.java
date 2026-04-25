package ejercicio6;

public class Estudiante extends Persona {
	private String carnet;
	private String carrera;
	
	public Estudiante(String carnet, String carrera) {
		super();
		this.carnet = carnet;
		this.carrera = carrera;
	}

	public String getCarnet() {
		return carnet;
	}

	public void setCarnet(String carnet) {
		this.carnet = carnet;
	}

	public String getCarrera() {
		return carrera;
	}

	public void setCarrera(String carrera) {
		this.carrera = carrera;
	}

	@Override
	public void presentarse() {
		System.out.println("Soy Yesmy " + " Carnet: " + getCarnet() + " Carrera: " + getCarrera());
	}
	
	

}
