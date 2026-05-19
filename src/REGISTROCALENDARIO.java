import java.time.LocalDate;

public class REGISTROCALENDARIO {

	private int dia;
	private int mes;
	private int año;
	private int hora; 
	private int minuto; 
	private String evento;
	
	
	public int getHora() {
		return hora;
	}
	public void setHora(int hora) {
		this.hora = hora;
	}
	public int getMinuto() {
		return minuto;
	}
	public void setMinuto(int minuto) {
		this.minuto = minuto;
	}
	
	public int getDia() {
		return dia;
	}
	public void setDia(int dia) {
		this.dia = dia;
	}
	public int getMes() {
		return mes;
	}
	public void setMes(int mes) {
		this.mes = mes;
	}
	public int getAño() {
		return año;
	}
	public void setAño(int año) {
		this.año = año;
	}

	public String getEvento() {
		return evento;
	}
	public void setEvento(String evento) {
		this.evento = evento;
	}
	public REGISTROCALENDARIO(int dia, int mes, int año, int hora, int minuto, String evento) {
		
		this.dia = dia;
		this.mes = mes;
		this.año = año;
		this.hora=hora;
		this.minuto=minuto;
		this.evento=evento;
	}

}
