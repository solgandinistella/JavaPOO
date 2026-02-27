package org.ch25.util;

import java.util.Date;

import org.ch25.util.nuevoBanco.CuentaDeUsuario;
public class ReciboSaldo {
	
	public static void Imprimir (CuentaDeUsuario c){
		System.out.println("+=================================================");
		System.out.println("| Cuenta No. " + c.getIdNumericoCuenta());
		System.out.println("| " + new Date());
		System.out.println("| Saldo : " + c.getSaldo());
		System.out.println("|                    Gracias :D ...");
		System.out.println("+=================================================");
	}//imprimir
}//class
