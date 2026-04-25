package ejercicio3;

public class Vendedor extends Empleado {
    private double comision;

	public Vendedor(String nombre, double comision) {
		super(nombre);
		this.comision = comision;
	}

	public double getComision() {
		return comision;
	}

	public void setComision(double comision) {
		this.comision = comision;
	}

	@Override
	public void resumen() {
		System.out.println("Nombre del vendcedor: " + getNombre() + " Comision: " + getComision());
	}


    
    

}
