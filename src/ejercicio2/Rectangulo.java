package ejercicio2;

public class Rectangulo extends Figura {

	public Rectangulo(double base, double altura) {
		super(base, altura);
	}
	
	

	@Override
	public void area() {
		System.out.println("El area del rectangulo es: " + getBase() * getAltura() );
	}

	
	
	}
	


