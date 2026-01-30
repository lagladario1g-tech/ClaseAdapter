/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package adapter;

/**
 *
 * @author labesp
 */
public class PagoAdapter implements Pago {
    private PagoEuro pagoEuro;
    

    public PagoAdapter(PagoEuro pagoEuro) {
	this.pagoEuro = pagoEuro;
    }

    @Override
    public void pagar(double monto) {
	
	double euros = monto*0.84;
	pagoEuro.PagoenEuros(euros);
    }
    
}
