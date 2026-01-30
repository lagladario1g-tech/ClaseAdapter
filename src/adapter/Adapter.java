
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package adapter;

import java.util.Scanner;

/**
 *
 * @author labesp
 */
public class Adapter {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
	Scanner sc= new Scanner( System.in);
	Pago pago = new PagoAdapter(new PagoEuro());
	Pago pago1= new PagoAdapterPesoC(new PagoPesoColom());
	boolean apagar= true;
	int op;
	do{
	    System.out.println("1.Pago en euros");
	    System.out.println("2.Pago en pesos colombianos ");
	    System.out.println("3.SALIR");
	    op= sc.nextInt();
	    sc.nextLine();
	    switch(op){
		case 1:
		    System.out.println("Cuanto desea transferir");
		    double dinero = sc.nextDouble();
		    pago.pagar(dinero);
		    
		    break;
		case 2:
		    System.out.println("Cuando desea transferir");
		    double dinero1 = sc.nextDouble();
		    pago1.pagar(dinero1);
		    break;
		case 3:
		    apagar= false;
		    break;
		default :
		    System.out.println("OPCION INVALIDA......");
		    break;
	
	    }
	    
	} while(apagar);
	
	
	sc.close();
	
    }
    
    
}
