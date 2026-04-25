package ejercicio8;

public class ProductoDigital extends Producto {
	private String tamanio;

	public ProductoDigital(String nombre, double precio, String tamanio) {
		super(nombre, precio);
		this.tamanio = tamanio;
	}

	public String getTamanio() {
		return tamanio;
	}

	public void setTamanio(String tamanio) {
		this.tamanio = tamanio;
	}

	@Override
	public void mostrarDescripcion() {
		System.out.println("Producto: " + getNombre() + " Precio " + getPrecio() + " Tamanio: " + getTamanio());
	}
	
	
	
	

}
