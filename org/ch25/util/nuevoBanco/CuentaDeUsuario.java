package org.ch25.util.nuevoBanco;

import java.text.DateFormat;
import java.util.Date;
import java.util.Random;

import org.ch25.util.Imprimible;

/**
 * La clase CuentaDeUsuario hace ...
 * @author Sol
 * @version 1.1
 */
public abstract class CuentaDeUsuario implements Imprimible{
	//Los números de cuenta del banco iniciarán después de 1000
	private static int consecutivo=1000; 
	protected double saldo;
	private int idNumericoCuenta;
	private String numeroCliente;
	private Date fechaApertura;
	private String nomCli;

	public CuentaDeUsuario(String nomCli) {
		this.nomCli = nomCli;
	}

	/**
	 * Descripción del método
	 * @param saldo {double} saldo del cliente...
	 * @param numeroCliente {string} número de cuenta
	 * @param fechaApertura {date} fecha en la que se abre la cuenta
	 * @param nomCli {string} el nombre del cliente
	 */
	public CuentaDeUsuario(double saldo, String numeroCliente, Date fechaApertura,
						   String nomCli) {
	    this.saldo = saldo;
	    CuentaDeUsuario.consecutivo++;
	    this.idNumericoCuenta = CuentaDeUsuario.consecutivo;
	    this.setNombreCliente(nomCli);
		this.numeroCliente = numeroCliente;
		if (numeroCliente.equals("0")){ //Se genera un número de cliente aleatorio
			this.numeroCliente =Integer.toString(getAbs());
	    }//if numCliente.equals
		this.fechaApertura = fechaApertura;
	}//constructor

	/**
	 * Détodo getAbs que devuelve un valor abosuluto
	 * @return {int} valor absoluto de ...
	 */
	private static int getAbs() {
		return Math.abs(new Random().nextInt());
	}

	public CuentaDeUsuario(double saldo) {
		this.saldo=saldo;
	}//constructor
	//Los métodos abstract deben ser implementados en la clase que hereda
	public abstract double retiro(double cantidad); 
	public abstract double deposito(double cantidad);
	public abstract double getSaldo();
	
	protected void setSaldo(double saldo) {
		this.saldo = saldo;
	}//setSaldo
	
	public static int getConsecutivo() {
		return consecutivo;
	}//getConsecutivo

	public int getIdNumericoCuenta() {
		return idNumericoCuenta;
	}//getNumeroCuenta

	public String getNumeroCliente() {
		return numeroCliente;
	}//getNumeroCliente

	public String getFechaApertura() {
		DateFormat format = 
				       DateFormat.getDateInstance(DateFormat.SHORT);
		return format.format(fechaApertura);
	}//getFechaApertura



	public String toString() {
		return "Saldo=" + saldo + ", Número de Cuenta=" + getIdNumericoCuenta()
				+ ", Número del Cliente=" + getNumeroCliente()
				+ ", Fecha de Apertura=" + getFechaApertura()
				+ ", Nombre del Cliente=" + getNombreCliente();
	}//toString

	public String getNomCli() {
		return nomCli;
	}

	public void setNomCli(String nomCli) {
		this.nomCli = nomCli;
	}
}//class









