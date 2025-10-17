/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author USER
 */
public class CuentaCorriente extends CuentaBancaria {
    private double cupoSobregiro; 

    // Constructor
    public CuentaCorriente(String numero, String nombreDueno, Fecha fechaApertura, double saldoInicial, double cupoSobregiro) {
        super(numero, nombreDueno, fechaApertura, saldoInicial);
        this.cupoSobregiro = cupoSobregiro;
    }
    
    
    public double getCupoSobregiro() { return cupoSobregiro; }
    public void setCupoSobregiro(double cupoSobregiro) { this.cupoSobregiro = cupoSobregiro; }

    
    @Override
    public boolean retirar(double valor) {
        
        double limiteTotal = this.getSaldo() + this.cupoSobregiro; 

        if (valor > 0 && limiteTotal >= valor) {
            
            this.setSaldo(this.getSaldo() - valor); 
            return true;
        }
        return false;
    }
    
    
    @Override
    public String toString() {
        return String.format("Tipo de Cuenta: Corriente | %s | Cupo Sobregiro Disponible: %.2f", 
                             super.imprimirDatos(), cupoSobregiro);
    }
}