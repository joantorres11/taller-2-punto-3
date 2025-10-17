/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author USER
 */
public class CuentaAhorros extends CuentaBancaria {

    
    public CuentaAhorros(String numero, String nombreDueno, Fecha fechaApertura, double saldoInicial) {
        
        super(numero, nombreDueno, fechaApertura, saldoInicial);
    }


    public boolean retirar(double valor, boolean conImpuesto) {
        if (conImpuesto) {
            double impuesto = valor * 0.01; 
            double valorTotal = valor + impuesto;
            
            
            if (valorTotal > 0) {
                
                return super.retirar(valorTotal); 
            }
            return false;
        } else {
            
            return super.retirar(valor); 
        }
    }
    
    
    @Override
    public String toString() {
        return "Tipo de Cuenta: Ahorros | " + super.imprimirDatos();
    }
}