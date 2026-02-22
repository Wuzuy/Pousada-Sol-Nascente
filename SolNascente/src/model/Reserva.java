package model;

import java.sql.Date;

public class Reserva {
	private int id;
	private int hospedeId;
	private int quartoId;
	private Date dataEntrada;
	private Date dataSaida;

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public int getHospedeId() {
		return hospedeId;
	}

	public void setHospedeId(int hospedeId) {
		this.hospedeId = hospedeId;
	}

	public int getQuartoId() {
		return quartoId;
	}

	public void setQuartoId(int quartoId) {
		this.quartoId = quartoId;
	}

	public Date getDataEntrada() {
		return dataEntrada;
	}

	public void setDataEntrada(Date dataEntrada) {
		this.dataEntrada = dataEntrada;
	}

	public Date getDataSaida() {
		return dataSaida;
	}

	public void setDataSaida(Date dataSaida) {
		this.dataSaida = dataSaida;
	}
}