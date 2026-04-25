package ejercicio10;

public class TrabajadorPorHora extends Trabajador{
	private int horas;
	private double pagoHora;
	
	public TrabajadorPorHora(int horas, double pagoHora) {
		super();
		this.horas = horas;
		this.pagoHora = pagoHora;
	}

	
	public int getHoras() {
		return horas;
	}


	public void setHoras(int horas) {
		this.horas = horas;
	}


	public double getPagoHora() {
		return pagoHora;
	}


	public void setPagoHora(double pagoHora) {
		this.pagoHora = pagoHora;
	}


	@Override
	public double calcularPago() {
		return (getHoras() * getPagoHora());
	}

	
	
	
	

}
