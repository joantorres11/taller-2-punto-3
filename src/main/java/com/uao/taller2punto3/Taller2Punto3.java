/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.uao.taller2punto3;

import Modelo.CuentaAhorros;
import Modelo.CuentaBancaria;
import Modelo.CuentaCorriente;
import Modelo.Fecha;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author USER
 */
public class Taller2Punto3 {

    public static void main(String[] args) {
        
        Fecha hoy = new Fecha(17, 10, 2025);
       
        CuentaAhorros cAhorros = new CuentaAhorros("AH001", "Ana Gómez", hoy, 500.00);
        CuentaCorriente cCorriente = new CuentaCorriente("CC002", "Javier Pérez", hoy, 100.00, 200.00);
        
        List<CuentaBancaria> cuentas = new ArrayList<>();
        cuentas.add(cAhorros);
        cuentas.add(cCorriente);
        
        System.out.println("--- Cuentas Iniciales (Polimorfismo con toString) ---");
        for (CuentaBancaria cuenta : cuentas) {
            System.out.println(cuenta.toString()); 
        }

        System.out.println("\n--- Operaciones Cuenta Corriente (Sobreescritura con Sobregiro) ---");
        System.out.println("Saldo antes del retiro: " + cCorriente.getSaldo()); // 100.00
        
        
        if (cCorriente.retirar(250.00)) { 
            System.out.println("Retiro de $250.00 EXITOSO. Nuevo Saldo: " + cCorriente.getSaldo()); 
        } else {
            System.out.println("Retiro fallido.");
        }
        
        
        System.out.println("\n--- Operaciones Cuenta Ahorros (Sobrecarga) ---");
        System.out.println("Saldo antes de consignar: " + cAhorros.getSaldo());
        cAhorros.consignar(100.00);
        System.out.println("Saldo después de consignar: " + cAhorros.getSaldo()); 
        
        
        if (cAhorros.retirar(100.00, true)) { 
            System.out.println("Retiro con impuesto de $100.00 EXITOSO. Nuevo Saldo: " + cAhorros.getSaldo());
        }

        System.out.println("\n--- Saldos Finales ---");
        System.out.println(cAhorros.getNombreDueno() + " (Ahorros): " + cAhorros.getSaldo());
        System.out.println(cCorriente.getNombreDueno() + " (Corriente): " + cCorriente.getSaldo());
        
        
    }
}
