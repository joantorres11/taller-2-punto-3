/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author USER
 */
public class CuentaBancaria {
     private String numero;
    private String nombreDueno;
    private Fecha fechaApertura;
    private double saldo;

    
    public CuentaBancaria(String numero, String nombreDueno, Fecha fechaApertura, double saldoInicial) {
        this.numero = numero;
        this.nombreDueno = nombreDueno;
        this.fechaApertura = fechaApertura;
        this.saldo = saldoInicial;
    }

    
    public String getNumero() { return numero; }
    public String getNombreDueno() { return nombreDueno; }
    public Fecha getFechaApertura() { return fechaApertura; }
    public double getSaldo() { return saldo; }
    
    
    public void setNumero(String numero) { this.numero = numero; }
    public void setNombreDueno(String nombreDueno) { this.nombreDueno = nombreDueno; }
    public void setFechaApertura(Fecha fechaApertura) { this.fechaApertura = fechaApertura; }
    public void setSaldo(double saldo) { this.saldo = saldo; }
    
    
    public void consignar(double valor) {
        if (valor > 0) {
            this.saldo += valor;
        }
    }

    
    public boolean retirar(double valor) {
        if (valor > 0 && this.saldo >= valor) {
            this.saldo -= valor;
            return true;
        }
        return false;
    }

    
    public String imprimirDatos() {
        return "Nro Cuenta: " + numero + ", Dueño: " + nombreDueno + 
               ", Apertura: " + fechaApertura.toString() + ", Saldo Actual: " + saldo;
    }
    
    
    @Override
    public String toString() {
        return "Tipo de Cuenta: Genérica | " + imprimirDatos();
    }
}
