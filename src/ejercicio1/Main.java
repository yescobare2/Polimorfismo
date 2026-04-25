package ejercicio1;

import ejercicio10.Trabajador;
import ejercicio10.TrabajadorPorHora;
import ejercicio2.Figura;
import ejercicio6.Persona;
import ejercicio7.Motocicleta;
import ejercicio7.Vehiculo;
import ejercicio8.Producto;
import ejercicio8.ProductoDigital;
import ejercicio9.Guitarra;
import ejercicio9.Instrumento;
import ejercicio2.Rectangulo;
import ejercicio3.Vendedor;
import ejercicio4.Cuenta;
import ejercicio4.CuentaAhorro;
import ejercicio5.Avion;
import ejercicio5.Transporte;
import ejercicio6.Estudiante;
import ejercicio3.Empleado;
public class Main {

	public static void main(String[] args) {
		//ejrcicio1
		Animal miPerro = new Perro();
		miPerro.hacerSonido();

		//ejercicio2
		Figura rectangulo1 = new Rectangulo(10, 8);
		rectangulo1.area();

		//ejercicio3
		Empleado vendedor1 = new Vendedor("Yesmy", 500);
		vendedor1.resumen();
		
		//ejercicio4
		Cuenta cuenta1 = new CuentaAhorro(500);
		cuenta1.depositar(100);
		System.out.println("Saldo: " + cuenta1.getSaldo());
		
		//ejercicio5
		Transporte avion1 = new Avion ();
		avion1.moverse();
		
		//ejercicio6
		Persona estudiante1 = new Estudiante("y123", "Sistemas");
	    estudiante1.presentarse();
	    
	    //ejercicio7
	    Vehiculo moto1 = new Motocicleta();
	    moto1.encender();
	    
	    //ejercicio8
	    Producto produc1 = new ProductoDigital("Leche", 15, "100ml");
	    produc1.mostrarDescripcion();
	    
	    //ejercicio9
	    Instrumento guitar1 = new Guitarra();
	    guitar1.tocar();
	    
	    //ejercicio10
	    Trabajador trab1 = new TrabajadorPorHora(25, 12);
	    System.out.println("Pago del trabajador: " + trab1.calcularPago());
	}
	
	/**
	 * 1. Herencia: Se utilizó 'extends' en todos los casos.
	 * 2. Encapsulamiento: Todos los atributos de todas las clases son 'private'.
	 * 3. Sobrescritura: Se usó @Override para cambiar el comportamiento en los subtipos.
	 * 4. Polimorfismo: En main, se usan referencias de clase base para objetos de clase hija.
	 * * Casos de prueba: Se instanciaron los subtipos y se ejecutaron los métodos 
	 * sobrescritos para validar que Java ejecuta la versión del objeto real (subtipo).
	 */
}
