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
	
	public Aliens(int tamanio, String color) {
		if(tamanio>5) {
			this.tamanio=5;
		}else if(tamanio>30) {
			this.tamanio=30;
		}else {
		this.tamanio = tamanio;
		}
		this.color = color;
		
		this.precioCuerpo=this.tamanio*0.20;
		this.precioExtremidad=this.tamanio*0.10;
		this.precioOjo=this.tamanio*0.05;
		
		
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
		String mensaje= "===Datos Aliens==="+
				"\n tamanio: "+tamanio+
				"\n color: "+color+
				"\n numeroOjos: "+numeroOjos+
				"\n numeroBrazos: "+numeroBrazos+
				"\n numeroPies: "+numeroPies+
				"\n precioExtremidad: "+precioExtremidad+
				"\n precioOjo: "+precioOjo+
				"\n precioCuerpo: "+precioCuerpo;
		System.out.println(mensaje);
	}

}
