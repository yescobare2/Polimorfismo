package ejercicio4;

public class CuentaAhorro extends Cuenta {
	private double interes = 0.10;

	public CuentaAhorro(double saldo) {
		super(saldo);
	}

	public double getInteres() {
		return interes;
	}

	public void setInteres(double interes) {
		this.interes = interes;
	}

	@Override
	public void depositar(double monto) {
		setSaldo(getSaldo() + monto + (monto * getInteres()));
	}
	
	
	

}
