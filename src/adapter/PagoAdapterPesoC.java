/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package adapter;

/**
 *
 * @author labesp
 */
public class PagoAdapterPesoC implements Pago{
    private PagoPesoColom pagoPesoC;

    public PagoAdapterPesoC(PagoPesoColom pagoPesoC) {
	this.pagoPesoC = pagoPesoC;
    }

    @Override
    public void pagar(double monto) {
	
	double pesos = monto *3666.04;
	pagoPesoC.PagoPesoCo(pesos);
    }
    
}
