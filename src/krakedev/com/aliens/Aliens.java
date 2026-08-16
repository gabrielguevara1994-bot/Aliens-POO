package krakedev.com.aliens;

public class Aliens {

	private int tamanio;
	private String color;
	private int numeroOjos;
	private int numeroBrazos;
	private int numeroPies;
	private double precioExtremidad;
	private double precioOjo;
	private double precioCuerpo;
	private double precioTotal;

	public double getPrecioTotal() {
		return precioTotal;
	}

	public Aliens(int tamanio, String color) {
		if (tamanio > 30) {
			this.tamanio = 30;
		} else if (tamanio < 5) {
			this.tamanio = 5;
		} else {
			this.tamanio = tamanio;
		}
		this.color = color;

		this.precioCuerpo = this.tamanio * 0.20;
		this.precioExtremidad = this.tamanio * 0.10;
		this.precioOjo = this.tamanio * 0.05;

		this.calcularPrecioTotal();

	}

	public int getTamanio() {
		return tamanio;
	}

	public String getColor() {
		return color;
	}

	public int getNumeroOjos() {
		return numeroOjos;
	}

	public int getNumeroBrazos() {
		return numeroBrazos;
	}

	public int getNumeroPies() {
		return numeroPies;
	}

	public double getPrecioExtremidad() {
		return precioExtremidad;
	}

	public double getPrecioOjo() {
		return precioOjo;
	}

	public double getPrecioCuerpo() {
		return precioCuerpo;
	}

	public void imprimir() {
		String mensaje = "===Datos Aliens===" + "\n tamanio: " + tamanio + "\n color: " + color + "\n numeroOjos: "
				+ numeroOjos + "\n numeroBrazos: " + numeroBrazos + "\n numeroPies: " + numeroPies
				+ "\n precioExtremidad: " + precioExtremidad + "\n precioOjo: " + precioOjo + "\n precioCuerpo: "
				+ precioCuerpo;
		System.out.println(mensaje);
	}

	public boolean agregarBrazos(int cantidadBrazos) {
		int totalExtremidades = this.numeroBrazos + this.numeroPies;
		if (totalExtremidades <= 10) {
			this.numeroBrazos = this.numeroBrazos + cantidadBrazos;
			this.calcularPrecioTotal();
			return true;
		} else {
			return false;
		}
	}

	public boolean agregarPies(int cantidadPies) {
		int totalExtremidades = this.numeroBrazos + this.numeroPies;
		if (totalExtremidades <= 10) {
			this.numeroPies = this.numeroPies + cantidadPies;
			this.calcularPrecioTotal();
			return true;
		} else {
			return false;
		}
	}

	public boolean agregarOjos(int cantidadOjos) {
		int maxOjos = 0;

		if (this.tamanio >= 5 && this.tamanio <= 10) {
			maxOjos = 3;
		} else if (this.tamanio > 10 && this.tamanio <= 20) {
			maxOjos = 5;
		} else if (this.tamanio > 20 && this.tamanio <= 30) {
			maxOjos = 7;
		}

		int totalOjos = this.numeroOjos + cantidadOjos;

		if (totalOjos <= maxOjos) {
			this.numeroOjos += cantidadOjos;
			this.calcularPrecioTotal();
			return true;
		} else {
			return false;
		}
	}

	public void calcularPrecioTotal() {
		int totalExtremidades = this.numeroBrazos + this.numeroPies;
		this.precioTotal = this.precioCuerpo + (totalExtremidades * this.precioExtremidad)
				+ (this.numeroOjos * this.precioOjo);
	}

}
